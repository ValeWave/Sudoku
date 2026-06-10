package co.edu.poligran.sudombia.model;

/**
 * Representa uno de los ecosistemas colombianos que el jugador explora en
 * SUDOMBIA (por ejemplo, la Sierra Nevada de Santa Marta o la Amazonía).
 * <p>
 * Cada ecosistema agrupa sus datos ambientales, las cuatro piezas del
 * rompecabezas fotográfico que el jugador va obteniendo, el sticker
 * coleccionable que se desbloquea al completarlo y su estado de bloqueo dentro
 * de la secuencia de juego.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class Ecosystem {

    /** Número de piezas (y por tanto de Sudokus) que componen un ecosistema. */
    public static final int TOTAL_PIECES = PuzzlePiece.PIECES_PER_IMAGE;

    /** Identificador numérico del ecosistema dentro del recorrido del juego. */
    private final int id;

    /** Nombre del ecosistema. */
    private final String name;

    /** Descripción breve de las características ambientales del ecosistema. */
    private final String description;

    /** Conjunto de las cuatro piezas del rompecabezas fotográfico. */
    private final PuzzlePiece[] pieces;

    /** Sticker coleccionable que se obtiene al completar el ecosistema. */
    private final Sticker sticker;

    /** Indica si el ecosistema está desbloqueado y disponible para jugar. */
    private boolean unlocked;

    /**
     * Construye un ecosistema con sus datos básicos y su sticker asociado. Se
     * inicializan automáticamente sus cuatro piezas (ninguna obtenida) y queda
     * bloqueado por defecto.
     *
     * @param id          identificador del ecosistema
     * @param name        nombre del ecosistema (no puede ser nulo ni vacío)
     * @param description descripción de sus características ambientales
     * @param sticker     sticker coleccionable asociado (no puede ser nulo)
     * @throws IllegalArgumentException si el nombre es vacío o el sticker es nulo
     */
    public Ecosystem(int id, String name, String description, Sticker sticker) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del ecosistema no puede estar vacío.");
        }
        if (sticker == null) {
            throw new IllegalArgumentException("El sticker del ecosistema no puede ser nulo.");
        }
        this.id = id;
        this.name = name;
        this.description = description;
        this.sticker = sticker;
        this.unlocked = false;
        this.pieces = new PuzzlePiece[TOTAL_PIECES];
        for (int i = 0; i < TOTAL_PIECES; i++) {
            this.pieces[i] = new PuzzlePiece(i);
        }
    }

    /**
     * Devuelve el identificador del ecosistema.
     *
     * @return identificador numérico
     */
    public int getId() {
        return id;
    }

    /**
     * Devuelve el nombre del ecosistema.
     *
     * @return nombre del ecosistema
     */
    public String getName() {
        return name;
    }

    /**
     * Devuelve la descripción de las características del ecosistema.
     *
     * @return descripción ambiental
     */
    public String getDescription() {
        return description;
    }

    /**
     * Devuelve el sticker coleccionable asociado al ecosistema.
     *
     * @return el sticker del ecosistema
     */
    public Sticker getSticker() {
        return sticker;
    }

    /**
     * Marca como obtenida la pieza del rompecabezas en la posición indicada,
     * lo que ocurre cuando el jugador resuelve el Sudoku correspondiente.
     *
     * @param pieceIndex posición de la pieza a obtener (0 a 3)
     * @return {@code true} si la pieza se obtuvo en esta llamada; {@code false}
     *         si ya estaba obtenida
     * @throws IndexOutOfBoundsException si el índice de la pieza es inválido
     */
    public boolean obtainPiece(int pieceIndex) {
        if (pieceIndex < 0 || pieceIndex >= TOTAL_PIECES) {
            throw new IndexOutOfBoundsException("Índice de pieza inválido: " + pieceIndex + ".");
        }
        return pieces[pieceIndex].markObtained();
    }

    /**
     * Cuenta cuántas piezas del rompecabezas ha obtenido el jugador.
     *
     * @return número de piezas obtenidas (entre 0 y 4)
     */
    public int getPiecesObtained() {
        int count = 0;
        for (PuzzlePiece piece : pieces) {
            if (piece.isObtained()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Indica si el ecosistema fue completado, es decir, si se obtuvieron sus
     * cuatro piezas.
     *
     * @return {@code true} si todas las piezas fueron obtenidas
     */
    public boolean isCompleted() {
        return getPiecesObtained() == TOTAL_PIECES;
    }

    /**
     * Calcula el progreso del ecosistema como una fracción entre 0 y 1.
     *
     * @return proporción de piezas obtenidas respecto al total
     */
    public double getProgress() {
        return (double) getPiecesObtained() / TOTAL_PIECES;
    }

    /**
     * Indica si el ecosistema está desbloqueado y disponible para jugar.
     *
     * @return {@code true} si el ecosistema está desbloqueado
     */
    public boolean isUnlocked() {
        return unlocked;
    }

    /**
     * Desbloquea el ecosistema para que el jugador pueda acceder a él.
     */
    public void unlock() {
        this.unlocked = true;
    }
}
