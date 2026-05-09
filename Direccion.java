package Personas;

/**
 * Clase Direccion que representa la direccion de un cliente.
 */
public class Direccion {
    /**
     * Provincia de la direccion.
     */
    public String provincia;

    /**
     * Canton de la direccion.
     */
    public String canton;

    /**
     * Distrito de la direccion.
     */
    public String distrito;

    /**
     * Detalles adicionales de la direccion, como número de casa o edificio.
     */
    public String detallesDireccion;

    /**
     * Crea un objeto Direccion con la información de direccion especificada.
     *
     * @param provincia        La provincia de la direccion.
     * @param canton           El Canton de la direccion.
     * @param distrito         El distrito de la direccion.
     * @param detallesDireccion Los detalles adicionales de la direccion (como número de casa o edificio).
     */
    public Direccion(String provincia, String canton, String distrito, String detallesDireccion) {
        this.provincia = provincia;
        this.canton = canton;
        this.distrito = distrito;
        this.detallesDireccion = detallesDireccion;
    }
}
