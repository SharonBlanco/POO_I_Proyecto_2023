package Pedidos;
import Personas.Cliente;
import Personas.Direccion;

/**
 * Clase que representa un pedido express en un restaurante.
 * Este tipo de pedido se realiza cuando un cliente solicita la entrega de productos a una direccion específica.
 */
public class Express extends Pedido {
    /**
     * direccion de entrega del producto.
     */
    private Direccion direccion;

    /**
     * Crea un objeto de tipo Pedido Express con la informacion especificada.
     *
     * @param cantidad La cantidad de productos en el pedido.
     * @param estado El estado del pedido (true si esta completo, false si esta pendiente).
     * @param cliente El cliente que realizó el pedido.
     * @param direccion La direccion de entrega del pedido.
     */
    public Express(short cantidad, boolean estado, Cliente cliente, Direccion direccion) {
        super(cantidad, estado, cliente);
        this.direccion = direccion;
    }

    /**
     * Establece la direccion de entrega del pedido express.
     *
     * @param direccion La direccion de entrega.
     */
    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    /**
     * Obtiene la direccion de entrega del pedido express.
     *
     * @return La direccion de entrega.
     */
    public Direccion getDireccion() {
        return this.direccion;
    }
}
