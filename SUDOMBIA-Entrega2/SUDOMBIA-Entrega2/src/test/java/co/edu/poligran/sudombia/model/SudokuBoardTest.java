package co.edu.poligran.sudombia.model;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas unitarias de la clase {@link SudokuBoard}.
 * <p>
 * Verifican la edición de celdas, el respeto de las celdas fijas, la validación
 * de jugadas, la detección de conflictos, el sistema de pistas y la condición de
 * victoria.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class SudokuBoardTest {

    /** Solución completa y válida utilizada como base en las pruebas. */
    private int[][] solution;

    /** Puzzle inicial derivado de la solución, con algunas celdas vacías. */
    private int[][] puzzle;

    /** Tablero bajo prueba. */
    private SudokuBoard board;

    /**
     * Prepara una solución válida conocida y un puzzle con dos celdas vacías
     * antes de cada prueba.
     */
    @Before
    public void setUp() {
        solution = new int[][]{
                {5, 3, 4, 6, 7, 8, 9, 1, 2},
                {6, 7, 2, 1, 9, 5, 3, 4, 8},
                {1, 9, 8, 3, 4, 2, 5, 6, 7},
                {8, 5, 9, 7, 6, 1, 4, 2, 3},
                {4, 2, 6, 8, 5, 3, 7, 9, 1},
                {7, 1, 3, 9, 2, 4, 8, 5, 6},
                {9, 6, 1, 5, 3, 7, 2, 8, 4},
                {2, 8, 7, 4, 1, 9, 6, 3, 5},
                {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };
        puzzle = new int[SudokuBoard.SIZE][SudokuBoard.SIZE];
        for (int r = 0; r < SudokuBoard.SIZE; r++) {
            System.arraycopy(solution[r], 0, puzzle[r], 0, SudokuBoard.SIZE);
        }
        // Vaciar dos celdas para que el jugador deba completarlas.
        puzzle[0][0] = SudokuBoard.EMPTY;
        puzzle[8][8] = SudokuBoard.EMPTY;
        board = new SudokuBoard(solution, puzzle);
    }

    /**
     * Verifica que las celdas reveladas en el puzzle se marquen como fijas y las
     * vacías como editables.
     */
    @Test
    public void celdasInicialesSeMarcanComoFijas() {
        assertTrue(board.isFixed(0, 1));
        assertFalse(board.isFixed(0, 0));
        assertFalse(board.isFixed(8, 8));
    }

    /**
     * Verifica que no se permita modificar una celda fija.
     */
    @Test
    public void noSePuedeModificarCeldaFija() {
        boolean modified = board.setCell(0, 1, 9);
        assertFalse(modified);
        assertEquals(3, board.getCell(0, 1));
    }

    /**
     * Verifica que una celda editable acepte un valor válido.
     */
    @Test
    public void sePuedeEscribirEnCeldaVacia() {
        boolean modified = board.setCell(0, 0, 5);
        assertTrue(modified);
        assertEquals(5, board.getCell(0, 0));
    }

    /**
     * Verifica que un valor fuera de rango lance una excepción.
     */
    @Test(expected = IllegalArgumentException.class)
    public void valorFueraDeRangoLanzaExcepcion() {
        board.setCell(0, 0, 10);
    }

    /**
     * Verifica que una posición fuera del tablero lance una excepción.
     */
    @Test(expected = IndexOutOfBoundsException.class)
    public void posicionFueraDeRangoLanzaExcepcion() {
        board.getCell(9, 0);
    }

    /**
     * Verifica que se acepte una colocación válida y se rechace una que repite un
     * número en la misma fila.
     */
    @Test
    public void validacionDeColocacion() {
        assertTrue(board.isValidPlacement(0, 0, 5));
        // En la fila 0 ya existe un 3 en la columna 1.
        assertFalse(board.isValidPlacement(0, 0, 3));
    }

    /**
     * Verifica la detección de la finalización del tablero antes y después de
     * llenar las celdas vacías.
     */
    @Test
    public void deteccionDeTableroCompleto() {
        assertFalse(board.isComplete());
        board.setCell(0, 0, 5);
        board.setCell(8, 8, 9);
        assertTrue(board.isComplete());
    }

    /**
     * Verifica que el tablero se reconozca como resuelto solo cuando coincide con
     * la solución.
     */
    @Test
    public void deteccionDeVictoria() {
        assertFalse(board.isSolved());
        board.setCell(0, 0, 5);
        board.setCell(8, 8, 9);
        assertTrue(board.isSolved());
    }

    /**
     * Verifica que un valor incorrecto complete el tablero pero no lo resuelva.
     */
    @Test
    public void tableroCompletoConErrorNoEsVictoria() {
        board.setCell(0, 0, 1);
        board.setCell(8, 8, 9);
        assertTrue(board.isComplete());
        assertFalse(board.isSolved());
    }

    /**
     * Verifica que un valor duplicado en una fila se reporte como conflicto.
     */
    @Test
    public void deteccionDeConflictos() {
        assertTrue(board.getConflicts().isEmpty());
        // Colocar un 3 en (0,0) genera conflicto con el 3 fijo de (0,1).
        board.setCell(0, 0, 3);
        List<int[]> conflicts = board.getConflicts();
        assertFalse(conflicts.isEmpty());
    }

    /**
     * Verifica que el uso de pistas decremente el contador y revele el valor
     * correcto, hasta agotarse.
     */
    @Test
    public void sistemaDePistas() {
        assertEquals(SudokuBoard.MAX_HINTS, board.getHintsRemaining());

        assertTrue(board.useHint());
        assertEquals(SudokuBoard.MAX_HINTS - 1, board.getHintsRemaining());
        // La primera celda vacía (0,0) debe quedar con su valor correcto.
        assertEquals(solution[0][0], board.getCell(0, 0));

        // Segunda pista revela la otra celda vacía.
        assertTrue(board.useHint());
        assertEquals(solution[8][8], board.getCell(8, 8));

        // Ya no quedan celdas vacías: la siguiente pista no hace nada.
        assertFalse(board.useHint());
    }

    /**
     * Verifica que reiniciar el tablero borre las celdas no fijas y restablezca
     * las pistas.
     */
    @Test
    public void reinicioDeTablero() {
        board.setCell(0, 0, 5);
        board.useHint();
        board.reset();
        assertEquals(SudokuBoard.EMPTY, board.getCell(0, 0));
        assertEquals(SudokuBoard.MAX_HINTS, board.getHintsRemaining());
        // Las celdas fijas se conservan.
        assertEquals(3, board.getCell(0, 1));
    }

    /**
     * Verifica que un tablero con dimensiones incorrectas lance una excepción.
     */
    @Test(expected = IllegalArgumentException.class)
    public void dimensionesInvalidasLanzanExcepcion() {
        new SudokuBoard(new int[8][9], new int[8][9]);
    }
}
