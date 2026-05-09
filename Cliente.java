package Personas;
import java.util.ArrayList;
import java.util.List;

import Pedidos.Pedido;

/**
 * Clase Cliente que representa a un cliente en el sistema.
 */
public class Cliente extends Persona {
    /**
     * Genero del cliente.
     */
    private String genero;

    /**
     * Edad del cliente.
     */
    private byte edad;

    /**
     * Lista de pedidos realizados por el cliente.
     */
    public List<Pedido> pedidos = new ArrayList<Pedido>();

    /**
     * Lista de direcciones asociadas al cliente.
     */
    public List<Direccion> direcciones = new ArrayList<Direccion>();

    /**
     * Crea un objeto Cliente con la información especificada.
     *
     * @param nombre            El nombre del cliente.
     * @param cedula            El número de cedula del cliente.
     * @param telefonos         Los números de telefono de contacto del cliente.
     * @param genero            El Genero del cliente.
     * @param edad              La edad del cliente.
     * @param provincia         La provincia de la direccion del cliente.
     * @param canton            El cantón de la direccion del cliente.
     * @param distrito          El distrito de la direccion del cliente.
     * @param detallesDireccion Los detalles de la direccion del cliente.
     */
    public Cliente(String nombre, int cedula, int telefonos, String genero, byte edad, String provincia, String canton,
                   String distrito, String detallesDireccion) {
        super(nombre, cedula, telefonos);
        this.genero = genero;
        this.edad = edad;
        Direccion direccion = new Direccion(provincia, canton, distrito, detallesDireccion);
        this.direcciones.add(direccion);
    }

    /**
     * Obtiene el Genero del cliente.
     *
     * @return El Genero del cliente.
     */
    public String getGenero() {
        return this.genero;
    }

    /**
     * Establece el Genero del cliente.
     *
     * @param genero El Genero del cliente a establecer.
     */
    public void setGenero(final String genero) {
        this.genero = genero;
    }

    /**
     * Obtiene la edad del cliente.
     *
     * @return La edad del cliente.
     */
    public byte getEdad() {
        return this.edad;
    }

    /**
     * Establece la edad del cliente.
     *
     * @param edad La edad del cliente a establecer.
     */
    public void setEdad(final byte edad) {
        this.edad = edad;
    }

    /**
     * Obtiene la provincia de la direccion del cliente.
     *
     * @return La provincia de la direccion del cliente.
     */
    public String getProvincia() {
        return this.direcciones.get(0).provincia;
    }

    /**
     * Obtiene la lista de pedidos realizados por el cliente.
     *
     * @return La lista de pedidos del cliente.
     */
    public List<Pedido> getPedidos() {
        return pedidos;
    }

    /**
     * Establece la lista de pedidos realizados por el cliente.
     *
     * @param pedidos La lista de pedidos del cliente a establecer.
     */
    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    /**
     * Obtiene la lista de direcciones asociadas al cliente.
     *
     * @return La lista de direcciones del cliente.
     */
    public List<Direccion> getDirecciones() {
        return direcciones;
    }

    /**
     * Establece la lista de direcciones asociadas al cliente.
     *
     * @param direcciones La lista de direcciones del cliente a establecer.
     */
    public void setDirecciones(List<Direccion> direcciones) {
        this.direcciones = direcciones;
    }
}
