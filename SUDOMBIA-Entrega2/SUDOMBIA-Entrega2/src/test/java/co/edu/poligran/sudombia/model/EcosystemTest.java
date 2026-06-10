package co.edu.poligran.sudombia.model;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas unitarias de la clase {@link Ecosystem}.
 * <p>
 * Verifican la obtención de piezas, el cálculo del progreso, la condición de
 * completitud y el desbloqueo del ecosistema.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class EcosystemTest {

    /** Ecosistema bajo prueba. */
    private Ecosystem ecosystem;

    /**
     * Crea un ecosistema de ejemplo con su sticker antes de cada prueba.
     */
    @Before
    public void setUp() {
        Sticker sticker = new Sticker("Amazonía", "Selva tropical", "25 °C a 35 °C",
                "Victoria regia", "Jaguar", "img/amazonia.png");
        ecosystem = new Ecosystem(2, "Amazonía", "Selva tropical húmeda", sticker);
    }

    /**
     * Verifica el estado inicial: bloqueado, sin piezas y con progreso cero.
     */
    @Test
    public void estadoInicialDelEcosistema() {
        assertFalse(ecosystem.isUnlocked());
        assertEquals(0, ecosystem.getPiecesObtained());
        assertFalse(ecosystem.isCompleted());
        assertEquals(0.0, ecosystem.getProgress(), 0.0001);
    }

    /**
     * Verifica que desbloquear el ecosistema cambie su estado.
     */
    @Test
    public void desbloqueoDelEcosistema() {
        ecosystem.unlock();
        assertTrue(ecosystem.isUnlocked());
    }

    /**
     * Verifica que obtener piezas incremente el conteo y el progreso.
     */
    @Test
    public void obtenerPiezasAumentaProgreso() {
        assertTrue(ecosystem.obtainPiece(0));
        assertTrue(ecosystem.obtainPiece(1));
        assertEquals(2, ecosystem.getPiecesObtained());
        assertEquals(0.5, ecosystem.getProgress(), 0.0001);
        assertFalse(ecosystem.isCompleted());
    }

    /**
     * Verifica que obtener la misma pieza dos veces no la cuente doble.
     */
    @Test
    public void noSeCuentaDosVecesLaMismaPieza() {
        assertTrue(ecosystem.obtainPiece(0));
        assertFalse(ecosystem.obtainPiece(0));
        assertEquals(1, ecosystem.getPiecesObtained());
    }

    /**
     * Verifica que reunir las cuatro piezas complete el ecosistema.
     */
    @Test
    public void reunirCuatroPiezasCompletaElEcosistema() {
        for (int i = 0; i < Ecosystem.TOTAL_PIECES; i++) {
            ecosystem.obtainPiece(i);
        }
        assertTrue(ecosystem.isCompleted());
        assertEquals(1.0, ecosystem.getProgress(), 0.0001);
    }

    /**
     * Verifica que un índice de pieza inválido lance una excepción.
     */
    @Test(expected = IndexOutOfBoundsException.class)
    public void indicePiezaInvalidoLanzaExcepcion() {
        ecosystem.obtainPiece(5);
    }

    /**
     * Verifica que crear un ecosistema sin sticker lance una excepción.
     */
    @Test(expected = IllegalArgumentException.class)
    public void ecosistemaSinStickerLanzaExcepcion() {
        new Ecosystem(1, "Tatacoa", "Desierto", null);
    }
}
