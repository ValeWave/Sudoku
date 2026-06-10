package co.edu.poligran.sudombia.model;

import java.util.Objects;

/**
 * Representa un sticker coleccionable que el jugador desbloquea al completar un
 * ecosistema en SUDOMBIA.
 * <p>
 * Cada sticker reúne la información educativa real del ecosistema (altitud, rango
 * de temperaturas, flora y fauna representativa) junto con la ruta de su imagen.
 * Los stickers se almacenan en la {@link Logbook} del jugador. La identidad de un
 * sticker se define por el nombre del ecosistema al que pertenece.
 * </p>
 *
 * @author Grupo 14 - SUDOMBIA
 * @version 1.0
 */
public class Sticker {

    /** Nombre del ecosistema al que pertenece el sticker. */
    private final String ecosystemName;

    /** Altitud o ubicación característica del ecosistema (dato educativo). */
    private final String altitude;

    /** Rango de temperaturas del ecosistema (dato educativo). */
    private final String temperatureRange;

    /** Especie o especies de flora representativa del ecosistema. */
    private final String flora;

    /** Especie o especies de fauna representativa del ecosistema. */
    private final String fauna;

    /** Ruta del recurso de imagen asociado al sticker. */
    private final String imagePath;

    /**
     * Construye un sticker coleccionable con sus datos educativos.
     *
     * @param ecosystemName    nombre del ecosistema (no puede ser nulo ni vacío)
     * @param altitude         altitud característica del ecosistema
     * @param temperatureRange rango de temperaturas del ecosistema
     * @param flora            flora representativa
     * @param fauna            fauna representativa
     * @param imagePath        ruta de la imagen del sticker
     * @throws IllegalArgumentException si el nombre del ecosistema es nulo o vacío
     */
    public Sticker(String ecosystemName, String altitude, String temperatureRange,
                   String flora, String fauna, String imagePath) {
        if (ecosystemName == null || ecosystemName.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del ecosistema no puede estar vacío.");
        }
        this.ecosystemName = ecosystemName;
        this.altitude = altitude;
        this.temperatureRange = temperatureRange;
        this.flora = flora;
        this.fauna = fauna;
        this.imagePath = imagePath;
    }

    /**
     * Devuelve el nombre del ecosistema al que pertenece el sticker.
     *
     * @return nombre del ecosistema
     */
    public String getEcosystemName() {
        return ecosystemName;
    }

    /**
     * Devuelve la altitud característica del ecosistema.
     *
     * @return cadena con la altitud
     */
    public String getAltitude() {
        return altitude;
    }

    /**
     * Devuelve el rango de temperaturas del ecosistema.
     *
     * @return cadena con el rango de temperaturas
     */
    public String getTemperatureRange() {
        return temperatureRange;
    }

    /**
     * Devuelve la flora representativa del ecosistema.
     *
     * @return cadena con la flora representativa
     */
    public String getFlora() {
        return flora;
    }

    /**
     * Devuelve la fauna representativa del ecosistema.
     *
     * @return cadena con la fauna representativa
     */
    public String getFauna() {
        return fauna;
    }

    /**
     * Devuelve la ruta de la imagen del sticker.
     *
     * @return ruta del recurso de imagen
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * Compara dos stickers por el nombre del ecosistema al que pertenecen.
     *
     * @param o objeto a comparar
     * @return {@code true} si el otro objeto es un sticker del mismo ecosistema
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Sticker)) {
            return false;
        }
        Sticker other = (Sticker) o;
        return ecosystemName.equals(other.ecosystemName);
    }

    /**
     * Calcula el código hash del sticker con base en el nombre del ecosistema.
     *
     * @return código hash coherente con {@link #equals(Object)}
     */
    @Override
    public int hashCode() {
        return Objects.hash(ecosystemName);
    }

    /**
     * Devuelve una representación textual breve del sticker.
     *
     * @return cadena con el nombre del ecosistema del sticker
     */
    @Override
    public String toString() {
        return "Sticker{" + ecosystemName + "}";
    }
}
