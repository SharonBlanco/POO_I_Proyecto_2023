package Pedidos;
import Personas.Cliente;

/**
 * Clase que representa un pedido de consumo local en un restaurante.
 * Este tipo de pedido se realiza cuando un cliente ordena comida en el local del restaurante.
 */
public class ConsumoLocal extends Pedido 
{
    /**
     * numero de mesa en la que el cliente realizo el consumo local.
     */
    private byte numeroMesa;

    /**
     * Crea un objeto de tipo ConsumoLocal con la informacion especificada.
     *
     * @param cantidad La cantidad de productos en el pedido.
     * @param estado El estado del pedido (true si está completo, false si está pendiente).
     * @param cliente El cliente que realizo el pedido.
     * @param numeroMesa El numero de la mesa en la que se realizo el consumo local.
     */
    public ConsumoLocal(short cantidad, boolean estado, Cliente cliente, byte numeroMesa) 
    {
        super(cantidad, estado, cliente);
        this.numeroMesa = numeroMesa;
    }

    /**
     * Establece el numero de mesa en la que se realizo el consumo local.
     *
     * @param numeroMesa El numero de la mesa.
     */
    public void setNumeroMesa(byte numeroMesa) 
    {
        this.numeroMesa = numeroMesa;
    }

    /**
     * Obtiene el numero de mesa en la que se realizo el consumo local.
     *
     * @return El numero de mesa.
     */
    public byte getNumeroMesa() 
    {
        return this.numeroMesa;
    }
}

