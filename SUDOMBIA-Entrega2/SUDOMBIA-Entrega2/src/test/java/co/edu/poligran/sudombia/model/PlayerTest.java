package co.edu.poligran.sudombia.model;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas unitarias de la clase {@link Player}.
 * <p>
 * Verifican el seguimiento del progreso, el desbloqueo secuencial de
 * ecosistemas, la recolección de stickers y la condición de finalización del
 * juego.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class PlayerTest {

    /** Jugador bajo prueba. */
    private Player player;

    /**
     * Crea un jugador nuevo antes de cada prueba.
     */
    @Before
    public void setUp() {
        player = new Player("Explorador");
    }

    /**
     * Verifica el estado inicial del jugador: sin ecosistemas completados, con
     * la bitácora vacía y solo el primer ecosistema desbloqueado.
     */
    @Test
    public void estadoInicialDelJugador() {
        assertEquals("Explorador", player.getName());
        assertEquals(0, player.getCompletedCount());
        assertTrue(player.getLogbook().isEmpty());
        assertEquals(0, player.getCurrentEcosystemIndex());
        assertTrue(player.isEcosystemUnlocked(0));
        assertFalse(player.isEcosystemUnlocked(1));
    }

    /**
     * Verifica que completar un ecosistema lo registre y desbloquee el siguiente.
     */
    @Test
    public void completarEcosistemaDesbloqueaElSiguiente() {
        assertTrue(player.completeEcosystem("Sierra Nevada"));
        assertTrue(player.hasCompleted("Sierra Nevada"));
        assertEquals(1, player.getCompletedCount());
        assertEquals(1, player.getCurrentEcosystemIndex());
        assertTrue(player.isEcosystemUnlocked(1));
    }

    /**
     * Verifica que completar dos veces el mismo ecosistema no lo cuente doble ni
     * avance de más.
     */
    @Test
    public void completarDosVecesNoAvanzaDeMas() {
        assertTrue(player.completeEcosystem("Sierra Nevada"));
        assertFalse(player.completeEcosystem("Sierra Nevada"));
        assertEquals(1, player.getCompletedCount());
        assertEquals(1, player.getCurrentEcosystemIndex());
    }

    /**
     * Verifica que el índice del ecosistema actual no supere el último disponible.
     */
    @Test
    public void elIndiceNoSuperaElUltimoEcosistema() {
        player.completeEcosystem("E1");
        player.completeEcosystem("E2");
        player.completeEcosystem("E3");
        player.completeEcosystem("E4");
        player.completeEcosystem("E5");
        assertEquals(Player.TOTAL_ECOSYSTEMS - 1, player.getCurrentEcosystemIndex());
        assertTrue(player.hasFinishedGame());
    }

    /**
     * Verifica que recolectar stickers los agregue a la bitácora del jugador.
     */
    @Test
    public void recolectarStickersAlimentaLaBitacora() {
        Sticker sticker = new Sticker("Páramo", "Altoandino", "0 °C a 10 °C",
                "Espeletia", "Oso andino", "img/paramo.png");
        assertTrue(player.collectSticker(sticker));
        assertEquals(1, player.getLogbook().size());
        // Recolectar el mismo sticker no lo duplica.
        assertFalse(player.collectSticker(sticker));
    }

    /**
     * Verifica que el conjunto de ecosistemas completados sea de solo lectura.
     */
    @Test(expected = UnsupportedOperationException.class)
    public void losEcosistemasCompletadosSonDeSoloLectura() {
        player.completeEcosystem("Sierra Nevada");
        player.getCompletedEcosystems().clear();
    }

    /**
     * Verifica que crear un jugador con nombre vacío lance una excepción.
     */
    @Test(expected = IllegalArgumentException.class)
    public void nombreVacioLanzaExcepcion() {
        new Player("   ");
    }
}
