package Pedidos;

import java.time.LocalDateTime;
import java.time.LocalTime;
import Personas.Cliente;

/**
 * Clase que representa un pedido para llevar en un restaurante.
 * Este tipo de pedido se realiza cuando un cliente solicita recoger los productos en el establecimiento en una fecha y hora programadas.
 */
public class ParaLlevar extends Pedido {

    /**
     * Fecha de recogida del pedido.
     */
    private LocalDateTime fechaRecogida = null;

    /**
     * Hora de recogida del pedido.
     */
    private LocalTime horaRecogida = null;

    /**
     * Crea un objeto de tipo Pedido para llevar con la información especificada.
     *
     * @param cantidad La cantidad de productos en el pedido.
     * @param estado El estado del pedido (true si está completo, false si está pendiente).
     * @param cliente El cliente que realizó el pedido.
     */
    public ParaLlevar(short cantidad, boolean estado, Cliente cliente) {
        super(cantidad, estado, cliente);
    }


    /**
     * Establece la fecha y hora actual como la fecha y hora de recogida del pedido.
     */
    public void establecerFechaYHoraRecogida() {
        this.fechaRecogida = LocalDateTime.now();
        this.horaRecogida = LocalTime.now();
    }

    /**
     * Obtiene la hora de recogida del pedido.
     *
     * @return La hora de recogida.
     */
    public LocalTime getHoraRecogida() {
        return this.horaRecogida;
    }

    /**
     * Establece la hora de recogida del pedido.
     *
     * @param value La hora de recogida a establecer.
     */
    public void setHoraRecogida(final LocalTime value) {
        this.horaRecogida = value;
    }

    /**
     * Obtiene la fecha de recogida del pedido.
     *
     * @return La fecha de recogida.
     */
    public LocalDateTime getFechaRecogida() {
        return this.fechaRecogida;
    }

    /**
     * Establece la fecha de recogida del pedido.
     *
     * @param fechaRecogida La fecha de recogida a establecer.
     */
    public void setFechaRecogida(LocalDateTime fechaRecogida) {
        this.fechaRecogida = fechaRecogida;
    }
}
