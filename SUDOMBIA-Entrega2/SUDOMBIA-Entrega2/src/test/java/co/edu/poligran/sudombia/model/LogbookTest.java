package co.edu.poligran.sudombia.model;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas unitarias de las clases {@link Logbook} y {@link Sticker}.
 * <p>
 * Verifican la inserción sin duplicados, la recuperación de stickers y la
 * igualdad de stickers por nombre de ecosistema.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class LogbookTest {

    /** Bitácora bajo prueba. */
    private Logbook logbook;

    /** Sticker de ejemplo de la Sierra Nevada. */
    private Sticker sierra;

    /**
     * Crea una bitácora vacía y un sticker de ejemplo antes de cada prueba.
     */
    @Before
    public void setUp() {
        logbook = new Logbook();
        sierra = new Sticker("Sierra Nevada", "6.779 m s. n. m.", "-5 °C a 5 °C",
                "Frailejón", "Oso andino", "img/sierra.png");
    }

    /**
     * Verifica que una bitácora recién creada esté vacía.
     */
    @Test
    public void bitacoraNuevaEstaVacia() {
        assertTrue(logbook.isEmpty());
        assertEquals(0, logbook.size());
    }

    /**
     * Verifica que se agregue un sticker y se pueda recuperar.
     */
    @Test
    public void agregarYRecuperarSticker() {
        assertTrue(logbook.addSticker(sierra));
        assertEquals(1, logbook.size());
        assertTrue(logbook.contains("Sierra Nevada"));
        assertSame(sierra, logbook.getSticker("Sierra Nevada"));
    }

    /**
     * Verifica que no se permitan stickers duplicados del mismo ecosistema.
     */
    @Test
    public void noSePermitenStickersDuplicados() {
        assertTrue(logbook.addSticker(sierra));
        Sticker duplicado = new Sticker("Sierra Nevada", "otra", "otra", "otra", "otra", "otra.png");
        assertFalse(logbook.addSticker(duplicado));
        assertEquals(1, logbook.size());
    }

    /**
     * Verifica que recuperar un ecosistema inexistente devuelva {@code null}.
     */
    @Test
    public void recuperarEcosistemaInexistenteDevuelveNull() {
        assertNull(logbook.getSticker("Amazonía"));
    }

    /**
     * Verifica que agregar un sticker nulo lance una excepción.
     */
    @Test(expected = IllegalArgumentException.class)
    public void agregarStickerNuloLanzaExcepcion() {
        logbook.addSticker(null);
    }

    /**
     * Verifica que la lista devuelta por la bitácora no sea modificable.
     */
    @Test(expected = UnsupportedOperationException.class)
    public void laListaDeStickersEsNoModificable() {
        logbook.addSticker(sierra);
        logbook.getAllStickers().clear();
    }

    /**
     * Verifica que dos stickers del mismo ecosistema sean considerados iguales.
     */
    @Test
    public void stickersDelMismoEcosistemaSonIguales() {
        Sticker otro = new Sticker("Sierra Nevada", "x", "y", "z", "w", "v.png");
        assertEquals(sierra, otro);
        assertEquals(sierra.hashCode(), otro.hashCode());
    }

    /**
     * Verifica que crear un sticker sin nombre de ecosistema lance una excepción.
     */
    @Test(expected = IllegalArgumentException.class)
    public void stickerSinNombreLanzaExcepcion() {
        new Sticker("  ", "a", "b", "c", "d", "e.png");
    }
}
