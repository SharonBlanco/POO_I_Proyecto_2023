package Personas;
/**
 * Clase Persona que representa a una persona.
 */
public class Persona {
    /**
     * Nombre de la persona.
     */
    private String nombre;

    /**
     * cedula de identidad de la persona.
     */
    private int cedula;

    /**
     * numero(s) de telefono de la persona.
     */
    private int telefonos;

    
    /**
     * Crea un objeto Persona con el nombre, numero de cedula y numero de telefonos especificados.
     *
     * @param nombre El nombre de la persona.
     * @param cedula El numero de cedula de la persona.
     * @param telefonos El numero de telefonos de contacto de la persona.
     */
    public Persona(String nombre, int cedula, int telefonos) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefonos = telefonos;
    }

    /**
     * Obtiene el nombre de la persona.
     * 
     * @return El nombre de la persona.
     */
    public String getNombre() {
        return this.nombre;
    }

    /**
     * Establece el nombre de la persona.
     * 
     * @param nombre El nombre de la persona a establecer.
     */
    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la cedula de identidad de la persona.
     * 
     * @return La cedula de identidad de la persona.
     */
    public int getCedula() {
        return this.cedula;
    }

    /**
     * Establece la cedula de identidad de la persona.
     * 
     * @param cedula La cedula de identidad de la persona a establecer.
     */
    public void setCedula(final int cedula) {
        this.cedula = cedula;
    }

    /**
     * Obtiene el numero de telefono(s) de la persona.
     * 
     * @return El numero de telefono(s) de la persona.
     */
    public int gettelefonos() {
        return this.telefonos;
    }

    /**
     * Establece el numero de telefono(s) de la persona.
     * 
     * @param telefonos El numero de telefono(s) de la persona a establecer.
     */
    public void settelefonos(final int telefonos) {
        this.telefonos = telefonos;
    }
}
