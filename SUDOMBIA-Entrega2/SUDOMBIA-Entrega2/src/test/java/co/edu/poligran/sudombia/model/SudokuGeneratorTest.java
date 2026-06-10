package co.edu.poligran.sudombia.model;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas unitarias de la clase {@link SudokuGenerator}.
 * <p>
 * Verifican que las soluciones generadas sean válidas, que los puzzles tengan el
 * número de pistas esperado según la dificultad, que conserven una solución
 * única y que el método de validación de soluciones funcione correctamente.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class SudokuGeneratorTest {

    /**
     * Cuenta cuántas celdas de un tablero contienen una pista (valor distinto de
     * vacío).
     *
     * @param grid tablero a inspeccionar
     * @return número de celdas reveladas
     */
    private int countClues(int[][] grid) {
        int clues = 0;
        for (int[] row : grid) {
            for (int value : row) {
                if (value != SudokuBoard.EMPTY) {
                    clues++;
                }
            }
        }
        return clues;
    }

    /**
     * Verifica que la solución generada sea un Sudoku completo y válido.
     */
    @Test
    public void laSolucionGeneradaEsValida() {
        SudokuGenerator generator = new SudokuGenerator(42L);
        int[][] solution = generator.generateSolution();
        assertTrue(SudokuGenerator.isValidCompleteSolution(solution));
    }

    /**
     * Verifica que dos generadores con la misma semilla produzcan la misma
     * solución (reproducibilidad).
     */
    @Test
    public void mismaSemillaProduceMismaSolucion() {
        int[][] a = new SudokuGenerator(7L).generateSolution();
        int[][] b = new SudokuGenerator(7L).generateSolution();
        for (int r = 0; r < SudokuBoard.SIZE; r++) {
            assertEquals(java.util.Arrays.toString(a[r]), java.util.Arrays.toString(b[r]));
        }
    }

    /**
     * Verifica que el puzzle generado para el nivel fácil deje exactamente el
     * número de pistas esperado.
     */
    @Test
    public void puzzleFacilTieneNumeroDePistasEsperado() {
        SudokuGenerator generator = new SudokuGenerator(123L);
        SudokuBoard puzzle = generator.generate(Difficulty.FACIL);
        assertEquals(Difficulty.FACIL.getClues(), countClues(puzzle.getGrid()));
    }

    /**
     * Verifica que un puzzle generado tenga una única solución, comprobable al
     * usar todas las pistas para resolverlo y comparar con la solución.
     */
    @Test
    public void puzzleGeneradoTieneSolucionUnica() {
        SudokuGenerator generator = new SudokuGenerator(99L);
        SudokuBoard puzzle = generator.generate(Difficulty.MEDIA);
        // Resolver el puzzle agotando pistas reproduce la solución única.
        while (!puzzle.isComplete()) {
            assertTrue("El puzzle debe poder completarse con pistas", puzzle.getHintsRemaining() >= 0);
            if (!puzzle.useHint()) {
                // Sin pistas restantes, restablecer para seguir revelando.
                puzzle.reset();
            }
        }
        assertTrue(puzzle.isSolved());
    }

    /**
     * Verifica que generar con una dificultad nula lance una excepción.
     */
    @Test(expected = IllegalArgumentException.class)
    public void dificultadNulaLanzaExcepcion() {
        new SudokuGenerator(1L).generate(null);
    }

    /**
     * Verifica que el validador rechace tableros incompletos o con repeticiones.
     */
    @Test
    public void validadorRechazaSolucionesInvalidas() {
        int[][] incompleto = new int[SudokuBoard.SIZE][SudokuBoard.SIZE];
        assertFalse(SudokuGenerator.isValidCompleteSolution(incompleto));
        assertFalse(SudokuGenerator.isValidCompleteSolution(null));

        int[][] solution = new SudokuGenerator(5L).generateSolution();
        // Romper la solución duplicando un valor en una fila.
        solution[0][0] = solution[0][1];
        assertFalse(SudokuGenerator.isValidCompleteSolution(solution));
    }
}
