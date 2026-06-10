package co.edu.poligran.sudombia.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Gestiona la Bitácora del jugador en SUDOMBIA, es decir, el álbum de stickers
 * coleccionables obtenidos al completar ecosistemas.
 * <p>
 * La bitácora almacena cada {@link Sticker} usando el nombre de su ecosistema
 * como clave, lo que garantiza que no existan stickers duplicados. El orden de
 * inserción se conserva para reflejar el avance del jugador.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class Logbook {

    /**
     * Mapa que asocia el nombre de cada ecosistema con su sticker coleccionado,
     * preservando el orden en que fueron agregados.
     */
    private final Map<String, Sticker> stickers;

    /**
     * Construye una bitácora vacía, sin stickers coleccionados.
     */
    public Logbook() {
        this.stickers = new LinkedHashMap<>();
    }

    /**
     * Agrega un sticker a la bitácora si aún no se ha coleccionado uno del mismo
     * ecosistema.
     *
     * @param sticker sticker a coleccionar (no puede ser nulo)
     * @return {@code true} si el sticker se agregó; {@code false} si ya existía
     *         uno del mismo ecosistema
     * @throws IllegalArgumentException si el sticker es nulo
     */
    public boolean addSticker(Sticker sticker) {
        if (sticker == null) {
            throw new IllegalArgumentException("El sticker no puede ser nulo.");
        }
        if (stickers.containsKey(sticker.getEcosystemName())) {
            return false;
        }
        stickers.put(sticker.getEcosystemName(), sticker);
        return true;
    }

    /**
     * Indica si la bitácora contiene un sticker del ecosistema indicado.
     *
     * @param ecosystemName nombre del ecosistema a consultar
     * @return {@code true} si existe un sticker de ese ecosistema
     */
    public boolean contains(String ecosystemName) {
        return stickers.containsKey(ecosystemName);
    }

    /**
     * Recupera el sticker correspondiente a un ecosistema.
     *
     * @param ecosystemName nombre del ecosistema
     * @return el sticker asociado, o {@code null} si no ha sido coleccionado
     */
    public Sticker getSticker(String ecosystemName) {
        return stickers.get(ecosystemName);
    }

    /**
     * Devuelve la cantidad de stickers coleccionados en la bitácora.
     *
     * @return número de stickers almacenados
     */
    public int size() {
        return stickers.size();
    }

    /**
     * Indica si la bitácora no contiene ningún sticker.
     *
     * @return {@code true} si la bitácora está vacía
     */
    public boolean isEmpty() {
        return stickers.isEmpty();
    }

    /**
     * Devuelve la lista de todos los stickers coleccionados, en su orden de
     * inserción.
     *
     * @return lista no modificable con los stickers de la bitácora
     */
    public List<Sticker> getAllStickers() {
        return Collections.unmodifiableList(new ArrayList<>(stickers.values()));
    }
}
