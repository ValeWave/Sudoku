package co.edu.poligran.sudombia.model;

/**
 * Enumeración que representa los cuatro niveles de dificultad de los Sudokus
 * dentro del juego SUDOMBIA.
 * <p>
 * Cada ecosistema del juego contiene exactamente cuatro Sudokus, uno por cada
 * nivel definido en esta enumeración. La dificultad determina cuántas celdas
 * (pistas) permanecen visibles al inicio del tablero: a mayor dificultad, menor
 * número de celdas reveladas.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public enum Difficulty {

    /** Nivel fácil: deja 45 celdas reveladas (36 celdas vacías). */
    FACIL("Fácil", 45),

    /** Nivel medio: deja 38 celdas reveladas (43 celdas vacías). */
    MEDIA("Media", 38),

    /** Nivel difícil: deja 32 celdas reveladas (49 celdas vacías). */
    DIFICIL("Difícil", 32),

    /** Nivel experto: deja 28 celdas reveladas (53 celdas vacías). */
    EXPERTO("Experto", 28);

    /**
     * Nombre legible del nivel de dificultad, pensado para mostrarse en la
     * interfaz gráfica del juego.
     */
    private final String displayName;

    /**
     * Número de celdas que permanecen reveladas (pistas iniciales) en un tablero
     * de 81 celdas para este nivel de dificultad.
     */
    private final int clues;

    /**
     * Construye un nivel de dificultad con su nombre legible y su número de
     * pistas iniciales.
     *
     * @param displayName nombre del nivel mostrado al jugador
     * @param clues       cantidad de celdas reveladas al iniciar el tablero
     */
    Difficulty(String displayName, int clues) {
        this.displayName = displayName;
        this.clues = clues;
    }

    /**
     * Devuelve el nombre legible del nivel de dificultad.
     *
     * @return el nombre del nivel para mostrar en pantalla (por ejemplo "Fácil")
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Devuelve el número de celdas reveladas (pistas) para este nivel.
     *
     * @return cantidad de pistas iniciales del tablero
     */
    public int getClues() {
        return clues;
    }

    /**
     * Calcula cuántas celdas deben quedar vacías al generar un tablero de este
     * nivel, asumiendo un tablero estándar de 81 celdas (9x9).
     *
     * @return número de celdas que el generador debe vaciar
     */
    public int getCellsToRemove() {
        return 81 - clues;
    }
}
