package co.edu.poligran.sudombia.model;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Representa al jugador de SUDOMBIA y almacena todo su progreso a lo largo de la
 * partida.
 * <p>
 * El jugador lleva el registro de los ecosistemas completados, mantiene su
 * Bitácora ({@link Logbook}) de stickers coleccionados y controla cuál es el
 * ecosistema más avanzado que tiene desbloqueado. Los ecosistemas se desbloquean
 * de forma secuencial: completar uno habilita el siguiente.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class Player {

    /** Número total de ecosistemas que componen el recorrido del juego. */
    public static final int TOTAL_ECOSYSTEMS = 5;

    /** Nombre del jugador. */
    private final String name;

    /** Bitácora con los stickers coleccionados por el jugador. */
    private final Logbook logbook;

    /**
     * Conjunto con los nombres de los ecosistemas que el jugador ya completó,
     * preservando el orden en que fueron completados.
     */
    private final Set<String> completedEcosystems;

    /**
     * Índice (base 0) del ecosistema más avanzado que el jugador tiene
     * desbloqueado dentro de la secuencia del juego.
     */
    private int currentEcosystemIndex;

    /**
     * Construye un jugador nuevo con la Bitácora vacía y solo el primer
     * ecosistema desbloqueado.
     *
     * @param name nombre del jugador (no puede ser nulo ni vacío)
     * @throws IllegalArgumentException si el nombre es nulo o está vacío
     */
    public Player(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del jugador no puede estar vacío.");
        }
        this.name = name;
        this.logbook = new Logbook();
        this.completedEcosystems = new LinkedHashSet<>();
        this.currentEcosystemIndex = 0;
    }

    /**
     * Devuelve el nombre del jugador.
     *
     * @return nombre del jugador
     */
    public String getName() {
        return name;
    }

    /**
     * Devuelve la Bitácora del jugador con sus stickers coleccionados.
     *
     * @return la bitácora del jugador
     */
    public Logbook getLogbook() {
        return logbook;
    }

    /**
     * Registra un ecosistema como completado y, si corresponde, desbloquea el
     * siguiente de la secuencia.
     *
     * @param ecosystemName nombre del ecosistema completado (no nulo ni vacío)
     * @return {@code true} si el ecosistema se marcó como completado por primera
     *         vez; {@code false} si ya estaba completado
     * @throws IllegalArgumentException si el nombre es nulo o está vacío
     */
    public boolean completeEcosystem(String ecosystemName) {
        if (ecosystemName == null || ecosystemName.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del ecosistema no puede estar vacío.");
        }
        boolean added = completedEcosystems.add(ecosystemName);
        if (added && currentEcosystemIndex < TOTAL_ECOSYSTEMS - 1) {
            currentEcosystemIndex++;
        }
        return added;
    }

    /**
     * Indica si el jugador ya completó un ecosistema determinado.
     *
     * @param ecosystemName nombre del ecosistema a consultar
     * @return {@code true} si el ecosistema fue completado
     */
    public boolean hasCompleted(String ecosystemName) {
        return completedEcosystems.contains(ecosystemName);
    }

    /**
     * Devuelve la cantidad de ecosistemas que el jugador ha completado.
     *
     * @return número de ecosistemas completados
     */
    public int getCompletedCount() {
        return completedEcosystems.size();
    }

    /**
     * Devuelve el índice del ecosistema más avanzado que el jugador tiene
     * desbloqueado.
     *
     * @return índice (base 0) del ecosistema actual
     */
    public int getCurrentEcosystemIndex() {
        return currentEcosystemIndex;
    }

    /**
     * Indica si un ecosistema, identificado por su índice, está desbloqueado para
     * el jugador. Un ecosistema está desbloqueado si su índice no supera al del
     * ecosistema actual.
     *
     * @param index índice del ecosistema a consultar (base 0)
     * @return {@code true} si el ecosistema está desbloqueado
     */
    public boolean isEcosystemUnlocked(int index) {
        return index >= 0 && index <= currentEcosystemIndex;
    }

    /**
     * Agrega un sticker a la Bitácora del jugador.
     *
     * @param sticker sticker a coleccionar
     * @return {@code true} si el sticker se agregó; {@code false} si ya existía
     * @throws IllegalArgumentException si el sticker es nulo
     */
    public boolean collectSticker(Sticker sticker) {
        return logbook.addSticker(sticker);
    }

    /**
     * Indica si el jugador completó todos los ecosistemas del juego.
     *
     * @return {@code true} si se completaron los cinco ecosistemas
     */
    public boolean hasFinishedGame() {
        return completedEcosystems.size() >= TOTAL_ECOSYSTEMS;
    }

    /**
     * Devuelve una vista no modificable de los nombres de los ecosistemas
     * completados, en su orden de finalización.
     *
     * @return conjunto no modificable con los ecosistemas completados
     */
    public Set<String> getCompletedEcosystems() {
        return Collections.unmodifiableSet(completedEcosystems);
    }
}
