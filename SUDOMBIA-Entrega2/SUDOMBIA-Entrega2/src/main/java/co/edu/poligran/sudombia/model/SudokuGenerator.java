package co.edu.poligran.sudombia.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Genera tableros de Sudoku válidos y con solución única para el juego SUDOMBIA.
 * <p>
 * El proceso de generación consta de dos fases. Primero se construye una
 * solución completa mediante backtracking con orden aleatorio de candidatos.
 * Luego se «vacían» celdas de forma aleatoria, verificando tras cada eliminación
 * que el tablero conserve una única solución; de este modo el puzzle entregado
 * al jugador siempre es resoluble de manera no ambigua.
 * </p>
 * <p>
 * El número de celdas a vaciar lo determina el nivel de {@link Difficulty}.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class SudokuGenerator {

    /** Tamaño del lado del tablero (9). */
    private static final int SIZE = SudokuBoard.SIZE;

    /** Tamaño del lado de cada subcuadrícula (3). */
    private static final int BOX = SudokuBoard.BOX_SIZE;

    /** Valor que representa una celda vacía durante la generación. */
    private static final int EMPTY = SudokuBoard.EMPTY;

    /**
     * Generador de números aleatorios usado para mezclar candidatos y elegir
     * celdas a vaciar. Puede inicializarse con semilla fija para reproducir
     * tableros en las pruebas unitarias.
     */
    private final Random random;

    /**
     * Construye un generador con una fuente de aleatoriedad no determinista.
     */
    public SudokuGenerator() {
        this.random = new Random();
    }

    /**
     * Construye un generador con una semilla fija, útil para obtener tableros
     * reproducibles dentro de las pruebas unitarias.
     *
     * @param seed semilla para el generador de números aleatorios
     */
    public SudokuGenerator(long seed) {
        this.random = new Random(seed);
    }

    /**
     * Genera una solución de Sudoku completa, válida y aleatoria.
     *
     * @return matriz 9x9 totalmente llena que cumple las reglas del Sudoku
     */
    public int[][] generateSolution() {
        int[][] board = new int[SIZE][SIZE];
        fill(board);
        return board;
    }

    /**
     * Genera un tablero de juego completo para el nivel de dificultad indicado.
     * <p>
     * Primero produce una solución completa y luego elimina celdas preservando
     * la unicidad de la solución, según la cantidad definida por la dificultad.
     * </p>
     *
     * @param difficulty nivel de dificultad que define cuántas celdas vaciar
     * @return un {@link SudokuBoard} listo para jugar con su solución asociada
     * @throws IllegalArgumentException si la dificultad es nula
     */
    public SudokuBoard generate(Difficulty difficulty) {
        if (difficulty == null) {
            throw new IllegalArgumentException("La dificultad no puede ser nula.");
        }
        int[][] solution = generateSolution();
        int[][] puzzle = digHoles(solution, difficulty.getCellsToRemove());
        return new SudokuBoard(solution, puzzle);
    }

    /**
     * Rellena recursivamente un tablero usando backtracking, probando los
     * candidatos en orden aleatorio para producir soluciones variadas.
     *
     * @param board tablero parcialmente lleno que se completará en el lugar
     * @return {@code true} si el tablero se completó con éxito
     */
    private boolean fill(int[][] board) {
        for (int pos = 0; pos < SIZE * SIZE; pos++) {
            int row = pos / SIZE;
            int col = pos % SIZE;
            if (board[row][col] == EMPTY) {
                List<Integer> candidates = shuffledDigits();
                for (int value : candidates) {
                    if (isSafe(board, row, col, value)) {
                        board[row][col] = value;
                        if (fill(board)) {
                            return true;
                        }
                        board[row][col] = EMPTY;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /**
     * Genera una lista con los dígitos del 1 al 9 en orden aleatorio.
     *
     * @return lista barajada de los dígitos del 1 al 9
     */
    private List<Integer> shuffledDigits() {
        List<Integer> digits = new ArrayList<>(SIZE);
        for (int d = 1; d <= SIZE; d++) {
            digits.add(d);
        }
        Collections.shuffle(digits, random);
        return digits;
    }

    /**
     * Elimina celdas de una solución completa intentando alcanzar la cantidad
     * solicitada, sin romper la unicidad de la solución.
     *
     * @param solution    solución completa de la que se parte
     * @param cellsToRemove cantidad de celdas que se desea vaciar
     * @return una nueva matriz 9x9 con las celdas vaciadas (0 en los huecos)
     */
    private int[][] digHoles(int[][] solution, int cellsToRemove) {
        int[][] puzzle = new int[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            System.arraycopy(solution[r], 0, puzzle[r], 0, SIZE);
        }

        List<Integer> positions = new ArrayList<>(SIZE * SIZE);
        for (int i = 0; i < SIZE * SIZE; i++) {
            positions.add(i);
        }
        Collections.shuffle(positions, random);

        int removed = 0;
        for (int pos : positions) {
            if (removed >= cellsToRemove) {
                break;
            }
            int row = pos / SIZE;
            int col = pos % SIZE;
            int backup = puzzle[row][col];
            puzzle[row][col] = EMPTY;
            if (countSolutions(puzzle, 2) != 1) {
                puzzle[row][col] = backup;
            } else {
                removed++;
            }
        }
        return puzzle;
    }

    /**
     * Cuenta el número de soluciones de un tablero, deteniéndose en cuanto
     * alcanza el límite indicado para evitar búsquedas innecesariamente largas.
     *
     * @param board tablero a resolver (se restaura a su estado original al final)
     * @param limit número máximo de soluciones a contar antes de detenerse
     * @return el número de soluciones halladas, acotado por {@code limit}
     */
    private int countSolutions(int[][] board, int limit) {
        for (int pos = 0; pos < SIZE * SIZE; pos++) {
            int row = pos / SIZE;
            int col = pos % SIZE;
            if (board[row][col] == EMPTY) {
                int count = 0;
                for (int value = 1; value <= SIZE; value++) {
                    if (isSafe(board, row, col, value)) {
                        board[row][col] = value;
                        count += countSolutions(board, limit - count);
                        board[row][col] = EMPTY;
                        if (count >= limit) {
                            return count;
                        }
                    }
                }
                return count;
            }
        }
        return 1;
    }

    /**
     * Verifica si un valor puede colocarse en una posición de una matriz sin
     * repetirse en su fila, columna o subcuadrícula 3x3.
     *
     * @param board tablero sobre el cual se evalúa
     * @param row   índice de fila
     * @param col   índice de columna
     * @param value dígito a evaluar
     * @return {@code true} si la colocación es segura según las reglas del Sudoku
     */
    private boolean isSafe(int[][] board, int row, int col, int value) {
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == value || board[i][col] == value) {
                return false;
            }
        }
        int boxRow = (row / BOX) * BOX;
        int boxCol = (col / BOX) * BOX;
        for (int r = boxRow; r < boxRow + BOX; r++) {
            for (int c = boxCol; c < boxCol + BOX; c++) {
                if (board[r][c] == value) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Comprueba si una matriz 9x9 representa una solución de Sudoku completa y
     * válida: sin celdas vacías y sin repeticiones en filas, columnas ni
     * subcuadrículas.
     *
     * @param board matriz a verificar
     * @return {@code true} si es una solución completa y válida
     */
    public static boolean isValidCompleteSolution(int[][] board) {
        if (board == null || board.length != SIZE) {
            return false;
        }
        for (int r = 0; r < SIZE; r++) {
            if (board[r] == null || board[r].length != SIZE) {
                return false;
            }
        }
        for (int i = 0; i < SIZE; i++) {
            boolean[] rowSeen = new boolean[SIZE + 1];
            boolean[] colSeen = new boolean[SIZE + 1];
            for (int j = 0; j < SIZE; j++) {
                int rowValue = board[i][j];
                int colValue = board[j][i];
                if (rowValue < 1 || rowValue > SIZE || rowSeen[rowValue]) {
                    return false;
                }
                if (colValue < 1 || colValue > SIZE || colSeen[colValue]) {
                    return false;
                }
                rowSeen[rowValue] = true;
                colSeen[colValue] = true;
            }
        }
        for (int boxRow = 0; boxRow < SIZE; boxRow += BOX) {
            for (int boxCol = 0; boxCol < SIZE; boxCol += BOX) {
                boolean[] seen = new boolean[SIZE + 1];
                for (int r = boxRow; r < boxRow + BOX; r++) {
                    for (int c = boxCol; c < boxCol + BOX; c++) {
                        int value = board[r][c];
                        if (value < 1 || value > SIZE || seen[value]) {
                            return false;
                        }
                        seen[value] = true;
                    }
                }
            }
        }
        return true;
    }
}
