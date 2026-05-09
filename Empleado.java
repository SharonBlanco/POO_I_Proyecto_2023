package Personas;
import java.util.ArrayList;
import java.util.List;

import RestaurantePaquete.Restaurante;

/**
 * Clase Empleado que representa a un empleado en un restaurante.
 */
public class Empleado extends Persona {
    /**
     * Tipo de empleado (por ejemplo, "Cocinero", "Repartidor", etc.).
     */
    private String tipo;

    /**
     * El restaurante al que esta asociado el empleado.
     */
    public Restaurante restaurante;

    

    /**
     * Crea un objeto Empleado con la información especificada, extendiendo la clase Persona.
     *
     * @param nombre      El nombre del empleado.
     * @param cedula      El número de cedula del empleado.
     * @param telefonos   Los números de telefono de contacto del empleado.
     * @param tipo        El tipo de empleado (por ejemplo, "Cocinero", "Repartidor", etc.).
     * @param restaurante El restaurante al que esta asociado el empleado.
     */
    public Empleado(String nombre, int cedula, int telefonos, String tipo, Restaurante restaurante) {
        super(nombre, cedula, telefonos);
        this.tipo = tipo;
        this.restaurante = restaurante;
    }

    /**
     * Metodo de acceso de lectura asociado al tipo de empleado.
     *
     * @return El tipo de empleado.
     */
    public String getTipo() {
        return this.tipo;
    }

    /**
     * Metodo de acceso de escritura asociado al tipo de empleado.
     *
     * @param value El tipo de empleado a establecer.
     */
    public void setTipo(final String value) {
        this.tipo = value;
    }

    /**
     * Metodo de acceso para obtener el restaurante al que esta asociado el empleado.
     *
     * @return El restaurante asociado al empleado.
     */
    public Restaurante getRestaurante() {
        return restaurante;
    }

    /**
     * Metodo de acceso para establecer el restaurante al que esta asociado el empleado.
     *
     * @param restaurante El restaurante a establecer.
     */
    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    
    
}
