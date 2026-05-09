package Pedidos;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalTime;

import Personas.Cliente;
import RestaurantePaquete.Producto;
import RestaurantePaquete.Restaurante;

/**
 * Clase que representa un pedido realizado en un restaurante.
 */
public class Pedido {
    /**
     * Costo total del pedido.
     */
    private float costoTotal;

    /**
     * Cantidad de productos en el pedido.
     */
    private short cantidad;

    /**
     * Fecha de realizacion del pedido.
     */
    private LocalDateTime fechaRealizacion;

    /**
     * Hora de realizacion del pedido.
     */
    private LocalTime hora;

    /**
     * Tiempo inicial del pedido.
     */
    private long tiempoInicio;

    /**
     * Tiempo final de la preparacion del pedido.
     */
    private long tiempoFinalPreparacion;

    /**
     * Tiempo final total del pedido.
     */
    private long tiempoFinalTotal;

    /**
     * Tiempo de preparacion del pedido.
     */
    private String tiempoPreparacion;

    /**
     * Tiempo de entrega del producto.
     */
    private String tiempoEntrega;

    /**
     * Estado del pedido.
     */
    private boolean estado;

    /**
     * Cliente que solicito el pedido.
     */
    public Cliente cliente;

    /**
     * Lista de productos del pedido.
     */
    public List<Producto> productos = new ArrayList<Producto>();

    /**
     * Crea un objeto Pedido con la informacion especificada.
     *
     * @param cantidad La cantidad de productos en el pedido.
     * @param estado   El estado del pedido (true si está completo, false si está pendiente).
     * @param cliente  El cliente que realizo el pedido.
     */
    public Pedido(short cantidad, boolean estado, Cliente cliente) {
        this.cantidad = cantidad;
        this.tiempoInicio = System.currentTimeMillis();
        this.fechaRealizacion = LocalDateTime.now();
        this.hora = LocalTime.now();
        this.estado = estado;
        this.cliente = cliente;
    }

    /**
     * Finaliza el pedido y registra el tiempo de finalización de la preparacion.
     * Debe llamarse cuando la preparacion del pedido se haya completado.
     */
    public void finalizarPedido() {
        this.tiempoFinalPreparacion = System.currentTimeMillis();
    }

    /**
     * Finaliza el pedido y registra el tiempo de finalizacion total.
     * Debe llamarse cuando el pedido se haya completado por completo.
     */
    public void finalizarPedidoTotal() {
        this.tiempoFinalTotal = System.currentTimeMillis();
    }

    /**
     * Método para registrar el tiempo total de entrega.
     * @return long tiempo de finalizacion
     */
    public long registrarTiempoTotal() 
    {
        return this.tiempoInicio - this.tiempoFinalTotal;
    }

    /**
     * Método para registrar el tiempo de preparacion.
     * @return long tiempo de finalizacion
     */
    public long registrarTiempoPreparacion(){
       return this.tiempoInicio - this.tiempoFinalPreparacion;
    }
    
    /**
     * Añade un producto al pedido.
     *
     * @param producto El producto que se va a añadir al pedido.
     */

     public void anadirProducto(Producto producto)
     {
     // Agrega el producto a la lista de productos del pedido
     this.productos.add(producto);
     }

    /**
 * Registra el costo total del pedido en el restaurante y actualiza el total de ventas del restaurante.
 *
 * @param restaurante El restaurante donde se registra el costo total del pedido.
 */
public void registrarCostoTotal(Restaurante restaurante) 
{
    // Calcula el costo total del pedido
    this.costoTotal = calcularCostoTotal();

    // Actualiza el total de ventas del restaurante sumando el costo total del pedido
    restaurante.setTotalVentas(restaurante.getTotalVentas() + costoTotal);
}


    /**
     * Cambia el descuento aplicado a un producto en el pedido.
     *
     * @param descuento El nuevo descuento a aplicar al primer producto en la lista.
     */
    public void cambiarDescuento(float descuento) {
        this.productos.get(0).setDescuento(descuento);
    }

    /**
     * Calcula el costo total del pedido, teniendo en cuenta los descuentos aplicados.
     *
     * @return El costo total del pedido considerando los descuentos.
     */
    public float calcularCostoTotal() {
        List<Producto> productos = this.productos;
        float costo = 0;

        // Itera a través de la lista de productos y suma el costo individual de cada uno,
        // restando cualquier descuento aplicado.
        for (Producto producto : productos) {
            costo = ((costo + producto.getCostoIndividual() - (producto.getCostoIndividual() * producto.getDescuento())) * this.cantidad);
        }

        return costo;
    }

    /**
     * Obtiene el costo total del pedido.
     *
     * @return El costo total del pedido.
     */
    public float getCostoTotal() {
        return this.costoTotal;
    }

    /**
     * Establece el costo total del pedido.
     *
     * @param costoTotal El costo total del pedido a establecer.
     */
    public void setCostoTotal(float costoTotal) {
        this.costoTotal = costoTotal;
    }

    /**
     * Establece la cantidad de productos.
     *
     * @param cantidad La cantidad de productos a establecer.
     */
    public void setCantidad(short cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Obtiene la cantidad de productos.
     *
     * @return La cantidad de productos.
     */
    public short getCantidad() {
        return this.cantidad;
    }

    /**
     * Establece la fecha de realizacion del pedido.
     *
     * @param fechaRealizacion La fecha de realizacion del pedido a establecer.
     */
    public void setFechaRealizacion(LocalDateTime fechaRealizacion) {
        this.fechaRealizacion = fechaRealizacion;
    }


    /**
     * Obtiene la fecha de realizacion del pedido.
     * @return La fecha de realizacion del pedido.
     */
    public LocalDateTime getFechaRealizacion() {
        return this.fechaRealizacion;
    }

    /**
     * Establece la hora de realizacion del pedido.
     * @param hora La hora de realizacion del pedido a establecer.
     */
    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    /**
     * Obtiene la hora de realizacion del pedido.
     * @return La hora de realizacion del pedido.
     */
    public LocalTime getHora() {
        return this.hora;
    }

    /**
     * Establece el tiempo de preparacion del pedido.
     * @param tiempoPreparacion El tiempo de preparacion del pedido a establecer.
     */
    public void setTiempoPreparacion(String tiempoPreparacion) {
        this.tiempoPreparacion = tiempoPreparacion;
    }

    /**
     * Obtiene el tiempo de preparacion del pedido.
     * @return El tiempo de preparacion del pedido.
     */
    public String getTiempoPreparacion() {
        return this.tiempoPreparacion;
    }

    /**
     * Establece el tiempo de entrega del producto.
     * @param tiempoEntrega El tiempo de entrega del producto a establecer.
     */
    public void setTiempoEntrega(String tiempoEntrega) {
        this.tiempoEntrega = tiempoEntrega;
    }

    /**
     * Establece el estado del pedido.
     * @param estado El estado del pedido a establecer.
     */
    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    /**
     * Obtiene el estado del pedido.
     * @return El estado del pedido.
     */
    public boolean isEstado() {
        return this.estado;
    }

    /**
     * Obtiene el tiempo de inicio del pedido.
     * @return El tiempo de inicio del pedido.
     */
    public long getTiempoInicio() {
        return tiempoInicio;
    }

    /**
     * Establece el tiempo de inicio del pedido.
     * @param tiempoInicio El tiempo de inicio del pedido a establecer.
     */
    public void setTiempoInicio(long tiempoInicio) {
        this.tiempoInicio = tiempoInicio;
    }

    /**
     * Obtiene el tiempo de finalizacion de la preparacion del pedido.
     * @return El tiempo de finalizacion de la preparacion del pedido.
     */
    public long getTiempoFinalPreparacion() {
        return tiempoFinalPreparacion;
    }

    /**
     * Establece el tiempo de finalización de la preparacion del pedido.
     * @param tiempoFinalPreparacion El tiempo de finalización de la preparacion del pedido a establecer.
     */
    public void setTiempoFinalPreparacion(long tiempoFinalPreparacion) {
        this.tiempoFinalPreparacion = tiempoFinalPreparacion;
    }

    /**
     * Obtiene el tiempo de finalización total del pedido.
     * @return El tiempo de finalización total del pedido.
     */
    public long getTiempoFinalTotal() {
        return tiempoFinalTotal;
    }

    /**
     * Establece el tiempo de finalización total del pedido.
     * @param tiempoFinalTotal El tiempo de finalizacion total del pedido a establecer.
     */
    public void setTiempoFinalTotal(long tiempoFinalTotal) {
        this.tiempoFinalTotal = tiempoFinalTotal;
    }

    /**
     * Obtiene el tiempo de entrega del producto.
     * @return El tiempo de entrega del producto.
     */
    public String getTiempoEntrega() {
        return tiempoEntrega;
    }

    /**
     * Obtiene el cliente que realizo el pedido.
     * @return El cliente que realizo el pedido.
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Establece el cliente que realizo el pedido.
     * @param cliente El cliente que realizo el pedido a establecer.
     */
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    /**
     * Obtiene la lista de productos del pedido.
     * @return La lista de productos del pedido.
     */
    public List<Producto> getProductos() {
        return productos;
    }

    /**
     * Establece la lista de productos del pedido.
     * @param productos La lista de productos del pedido a establecer.
     */
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

}
