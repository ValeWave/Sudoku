package co.edu.poligran.sudombia.model;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas unitarias de las clases {@link Difficulty} y {@link PuzzlePiece}.
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class DifficultyAndPieceTest {

    /**
     * Verifica que el número de celdas a vaciar sea coherente con las pistas de
     * cada nivel (pistas + celdas vacías = 81).
     */
    @Test
    public void celdasAVaciarSonCoherentesConPistas() {
        for (Difficulty difficulty : Difficulty.values()) {
            assertEquals(81 - difficulty.getClues(), difficulty.getCellsToRemove());
        }
    }

    /**
     * Verifica que la dificultad mayor deje menos pistas que la dificultad menor.
     */
    @Test
    public void mayorDificultadDejaMenosPistas() {
        assertTrue(Difficulty.EXPERTO.getClues() < Difficulty.FACIL.getClues());
    }

    /**
     * Verifica que cada nivel tenga un nombre legible no vacío.
     */
    @Test
    public void cadaNivelTieneNombreLegible() {
        for (Difficulty difficulty : Difficulty.values()) {
            assertFalse(difficulty.getDisplayName().isEmpty());
        }
    }

    /**
     * Verifica que una pieza recién creada no esté obtenida y conserve su
     * posición.
     */
    @Test
    public void piezaNuevaNoEstaObtenida() {
        PuzzlePiece piece = new PuzzlePiece(2);
        assertEquals(2, piece.getPosition());
        assertFalse(piece.isObtained());
    }

    /**
     * Verifica que marcar una pieza la registre como obtenida una sola vez.
     */
    @Test
    public void marcarPiezaSoloFuncionaUnaVez() {
        PuzzlePiece piece = new PuzzlePiece(0);
        assertTrue(piece.markObtained());
        assertTrue(piece.isObtained());
        assertFalse(piece.markObtained());
    }

    /**
     * Verifica que una posición de pieza inválida lance una excepción.
     */
    @Test(expected = IllegalArgumentException.class)
    public void posicionDePiezaInvalidaLanzaExcepcion() {
        new PuzzlePiece(4);
    }
}
