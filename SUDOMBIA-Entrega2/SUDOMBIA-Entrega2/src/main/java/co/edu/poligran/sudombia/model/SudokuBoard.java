package co.edu.poligran.sudombia.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un tablero de Sudoku de 9x9 dentro del juego SUDOMBIA y concentra
 * la lógica de negocio asociada a su resolución.
 * <p>
 * La clase mantiene tres estructuras paralelas: la solución completa y correcta
 * del tablero, el estado actual editado por el jugador, y una matriz que indica
 * qué celdas son fijas (pistas iniciales que no pueden modificarse). Además
 * administra el sistema de pistas, la detección de conflictos según las reglas
 * del Sudoku y la verificación de la victoria.
 * </p>
 * <p>
 * Una celda vacía se representa con el valor {@link #EMPTY} (cero). Los valores
 * válidos para una jugada son los dígitos del 1 al 9.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class SudokuBoard {

    /** Tamaño del lado del tablero (9 filas y 9 columnas). */
    public static final int SIZE = 9;

    /** Tamaño del lado de cada subcuadrícula interna (bloques de 3x3). */
    public static final int BOX_SIZE = 3;

    /** Valor que representa una celda vacía dentro del tablero. */
    public static final int EMPTY = 0;

    /** Número máximo de pistas que el jugador puede solicitar por tablero. */
    public static final int MAX_HINTS = 3;

    /**
     * Matriz 9x9 con la solución completa y correcta del Sudoku. Se utiliza para
     * verificar la victoria y para revelar celdas al solicitar una pista.
     */
    private final int[][] solution;

    /**
     * Matriz 9x9 con el estado actual del tablero tal como lo va completando el
     * jugador. Las celdas vacías contienen el valor {@link #EMPTY}.
     */
    private final int[][] grid;

    /**
     * Matriz 9x9 de banderas booleanas; cada posición es {@code true} cuando la
     * celda correspondiente es una pista inicial fija que no puede modificarse.
     */
    private final boolean[][] fixed;

    /** Número de pistas que todavía puede solicitar el jugador en este tablero. */
    private int hintsRemaining;

    /**
     * Construye un tablero de Sudoku a partir de su solución completa y del
     * estado inicial (puzzle) que verá el jugador.
     * <p>
     * Las celdas distintas de {@link #EMPTY} dentro del arreglo {@code puzzle}
     * se marcan como fijas. Ambas matrices se copian internamente para evitar
     * que cambios externos afecten el estado del tablero.
     * </p>
     *
     * @param solution matriz 9x9 con la solución correcta (dígitos 1 a 9)
     * @param puzzle   matriz 9x9 con el estado inicial (0 indica celda vacía)
     * @throws IllegalArgumentException si alguna matriz es nula o no es de 9x9
     */
    public SudokuBoard(int[][] solution, int[][] puzzle) {
        if (solution == null || puzzle == null) {
            throw new IllegalArgumentException("La solución y el puzzle no pueden ser nulos.");
        }
        validateDimensions(solution);
        validateDimensions(puzzle);

        this.solution = copyOf(solution);
        this.grid = copyOf(puzzle);
        this.fixed = new boolean[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                this.fixed[r][c] = puzzle[r][c] != EMPTY;
            }
        }
        this.hintsRemaining = MAX_HINTS;
    }

    /**
     * Verifica que una matriz tenga exactamente 9 filas y 9 columnas.
     *
     * @param matrix matriz a validar
     * @throws IllegalArgumentException si la matriz no es de 9x9
     */
    private void validateDimensions(int[][] matrix) {
        if (matrix.length != SIZE) {
            throw new IllegalArgumentException("El tablero debe tener 9 filas.");
        }
        for (int[] row : matrix) {
            if (row == null || row.length != SIZE) {
                throw new IllegalArgumentException("El tablero debe tener 9 columnas por fila.");
            }
        }
    }

    /**
     * Crea una copia independiente de una matriz 9x9.
     *
     * @param source matriz origen
     * @return una nueva matriz con los mismos valores que {@code source}
     */
    private int[][] copyOf(int[][] source) {
        int[][] copy = new int[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            System.arraycopy(source[r], 0, copy[r], 0, SIZE);
        }
        return copy;
    }

    /**
     * Comprueba que la posición indicada esté dentro de los límites del tablero.
     *
     * @param row índice de fila
     * @param col índice de columna
     * @throws IndexOutOfBoundsException si la fila o la columna están fuera de rango
     */
    private void checkBounds(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            throw new IndexOutOfBoundsException("Posición fuera del tablero: (" + row + ", " + col + ").");
        }
    }

    /**
     * Devuelve el valor actual de una celda del tablero.
     *
     * @param row índice de fila (0 a 8)
     * @param col índice de columna (0 a 8)
     * @return el dígito presente en la celda, o {@link #EMPTY} si está vacía
     * @throws IndexOutOfBoundsException si la posición está fuera del tablero
     */
    public int getCell(int row, int col) {
        checkBounds(row, col);
        return grid[row][col];
    }

    /**
     * Indica si una celda es una pista fija que no puede modificarse.
     *
     * @param row índice de fila (0 a 8)
     * @param col índice de columna (0 a 8)
     * @return {@code true} si la celda es fija; {@code false} en caso contrario
     * @throws IndexOutOfBoundsException si la posición está fuera del tablero
     */
    public boolean isFixed(int row, int col) {
        checkBounds(row, col);
        return fixed[row][col];
    }

    /**
     * Coloca o borra un valor en una celda editable del tablero.
     * <p>
     * Usar {@link #EMPTY} como valor borra el contenido de la celda. No se
     * permite modificar celdas fijas.
     * </p>
     *
     * @param row   índice de fila (0 a 8)
     * @param col   índice de columna (0 a 8)
     * @param value dígito a colocar (0 para borrar, 1 a 9 para escribir)
     * @return {@code true} si la celda se modificó; {@code false} si era fija
     * @throws IndexOutOfBoundsException si la posición está fuera del tablero
     * @throws IllegalArgumentException  si el valor no está entre 0 y 9
     */
    public boolean setCell(int row, int col, int value) {
        checkBounds(row, col);
        if (value < EMPTY || value > SIZE) {
            throw new IllegalArgumentException("El valor debe estar entre 0 y 9.");
        }
        if (fixed[row][col]) {
            return false;
        }
        grid[row][col] = value;
        return true;
    }

    /**
     * Determina si un valor puede colocarse en una celda sin violar las reglas
     * del Sudoku, ignorando el contenido actual de esa misma celda.
     * <p>
     * Comprueba que el dígito no se repita en la fila, en la columna ni en la
     * subcuadrícula 3x3 correspondiente.
     * </p>
     *
     * @param row   índice de fila (0 a 8)
     * @param col   índice de columna (0 a 8)
     * @param value dígito a evaluar (1 a 9)
     * @return {@code true} si la colocación respeta las reglas del Sudoku
     * @throws IndexOutOfBoundsException si la posición está fuera del tablero
     * @throws IllegalArgumentException  si el valor no está entre 1 y 9
     */
    public boolean isValidPlacement(int row, int col, int value) {
        checkBounds(row, col);
        if (value < 1 || value > SIZE) {
            throw new IllegalArgumentException("El valor a validar debe estar entre 1 y 9.");
        }
        for (int i = 0; i < SIZE; i++) {
            if (i != col && grid[row][i] == value) {
                return false;
            }
            if (i != row && grid[i][col] == value) {
                return false;
            }
        }
        int boxRow = (row / BOX_SIZE) * BOX_SIZE;
        int boxCol = (col / BOX_SIZE) * BOX_SIZE;
        for (int r = boxRow; r < boxRow + BOX_SIZE; r++) {
            for (int c = boxCol; c < boxCol + BOX_SIZE; c++) {
                if ((r != row || c != col) && grid[r][c] == value) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Indica si el tablero está completamente lleno, es decir, si no queda
     * ninguna celda vacía. No verifica si la solución es correcta.
     *
     * @return {@code true} si todas las celdas tienen un valor distinto de cero
     */
    public boolean isComplete() {
        for (int[] row : grid) {
            for (int value : row) {
                if (value == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Indica si el jugador resolvió correctamente el Sudoku, comparando el estado
     * actual del tablero con la solución almacenada.
     *
     * @return {@code true} si el tablero coincide exactamente con la solución
     */
    public boolean isSolved() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] != solution[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Recopila todas las celdas que actualmente infringen las reglas del Sudoku.
     * <p>
     * Una celda se considera en conflicto si su valor (distinto de vacío) se
     * repite en su misma fila, columna o subcuadrícula. Este método da soporte
     * al botón «Comprobar» de la interfaz, que resalta los errores.
     * </p>
     *
     * @return lista de posiciones en conflicto; cada elemento es un arreglo
     *         {@code [fila, columna]}. La lista está vacía si no hay errores.
     */
    public List<int[]> getConflicts() {
        List<int[]> conflicts = new ArrayList<>();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                int value = grid[r][c];
                if (value != EMPTY && !isValidPlacement(r, c, value)) {
                    conflicts.add(new int[]{r, c});
                }
            }
        }
        return conflicts;
    }

    /**
     * Revela una celda vacía colocando su valor correcto desde la solución y
     * consume una de las pistas disponibles.
     * <p>
     * La celda revelada se marca como fija para que el jugador no pueda borrarla.
     * Si no quedan pistas o no hay celdas vacías, no se realiza ningún cambio.
     * </p>
     *
     * @return {@code true} si se reveló una celda; {@code false} si no quedaban
     *         pistas o el tablero ya estaba completo
     */
    public boolean useHint() {
        if (hintsRemaining <= 0) {
            return false;
        }
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] == EMPTY) {
                    grid[r][c] = solution[r][c];
                    fixed[r][c] = true;
                    hintsRemaining--;
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Devuelve el número de pistas que el jugador aún puede solicitar.
     *
     * @return cantidad de pistas restantes
     */
    public int getHintsRemaining() {
        return hintsRemaining;
    }

    /**
     * Reinicia el tablero a su estado inicial: borra todas las celdas que no son
     * fijas y restablece el contador de pistas a {@link #MAX_HINTS}.
     */
    public void reset() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (!fixed[r][c]) {
                    grid[r][c] = EMPTY;
                }
            }
        }
        hintsRemaining = MAX_HINTS;
    }

    /**
     * Devuelve una copia del estado actual del tablero del jugador.
     *
     * @return matriz 9x9 con los valores actuales (independiente del interno)
     */
    public int[][] getGrid() {
        return copyOf(grid);
    }
}
