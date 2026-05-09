package Personas;
/**
 * Clase MedioTransporte que representa un medio de transporte.
 */
public class MedioTransporte {
    /**
     * Placa del medio de transporte.
     */
    private String placa;

    /**
     * Tipo de medio de transporte (por ejemplo, "Automovil", "Motocicleta", etc.).
     */
    private String tipo;

    /**
     * Detalles del medio de transporte.
     */
    private String detalles;

    /**
     * Crea un objeto Medio de Transporte con la informacion de placa, tipo y detalles especificados.
     *
     * @param placa    La placa del medio de transporte
     * @param tipo     El tipo de medio de transporte.
     * @param detalles Detalles adicionales sobre el medio de transporte.
     */
    public MedioTransporte(String placa, String tipo, String detalles) {
        this.placa = placa;
        this.tipo = tipo;
        this.detalles = detalles;
    }

    /**
     * Metodo de acceso para obtener la placa del medio de transporte.
     *
     * @return La placa del medio de transporte.
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * Metodo de acceso para obtener el tipo de medio de transporte.
     *
     * @return El tipo de medio de transporte.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Metodo de acceso para obtener los detalles del medio de transporte.
     *
     * @return Los detalles del medio de transporte.
     */
    public String getDetalles() {
        return detalles;
    }

    /**
     * Metodo de actualizacion para establecer la placa del medio de transporte.
     *
     * @param placa La placa del medio de transporte a establecer.
     */
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    /**
     * Metodo de actualizacion para establecer el tipo de medio de transporte.
     *
     * @param tipo El tipo de medio de transporte a establecer.
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Metodo de actualizacion para establecer los detalles del medio de transporte.
     *
     * @param detalles Los detalles del medio de transporte a establecer.
     */
    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }
}
