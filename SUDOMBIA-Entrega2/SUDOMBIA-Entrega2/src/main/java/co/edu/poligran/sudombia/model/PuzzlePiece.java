package co.edu.poligran.sudombia.model;

/**
 * Representa una pieza del rompecabezas fotográfico de un ecosistema en SUDOMBIA.
 * <p>
 * Cada ecosistema se compone de cuatro piezas; el jugador obtiene una pieza cada
 * vez que resuelve uno de los cuatro Sudokus del ecosistema. Esta clase registra
 * la posición de la pieza dentro de la imagen completa y si ya fue obtenida.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class PuzzlePiece {

    /** Número total de piezas que conforman la imagen de cada ecosistema. */
    public static final int PIECES_PER_IMAGE = 4;

    /**
     * Posición de la pieza dentro de la imagen completa, en el rango de 0 a 3.
     */
    private final int position;

    /** Indica si la pieza ya fue obtenida por el jugador. */
    private boolean obtained;

    /**
     * Construye una pieza de rompecabezas en una posición determinada. La pieza
     * se crea sin obtener.
     *
     * @param position posición de la pieza dentro de la imagen (0 a 3)
     * @throws IllegalArgumentException si la posición está fuera del rango válido
     */
    public PuzzlePiece(int position) {
        if (position < 0 || position >= PIECES_PER_IMAGE) {
            throw new IllegalArgumentException(
                    "La posición de la pieza debe estar entre 0 y " + (PIECES_PER_IMAGE - 1) + ".");
        }
        this.position = position;
        this.obtained = false;
    }

    /**
     * Devuelve la posición de la pieza dentro de la imagen completa.
     *
     * @return índice de posición de la pieza (0 a 3)
     */
    public int getPosition() {
        return position;
    }

    /**
     * Indica si la pieza ya fue obtenida por el jugador.
     *
     * @return {@code true} si la pieza fue obtenida; {@code false} en caso contrario
     */
    public boolean isObtained() {
        return obtained;
    }

    /**
     * Marca la pieza como obtenida.
     *
     * @return {@code true} si el estado cambió (no estaba obtenida); {@code false}
     *         si la pieza ya había sido obtenida previamente
     */
    public boolean markObtained() {
        if (obtained) {
            return false;
        }
        obtained = true;
        return true;
    }
}
