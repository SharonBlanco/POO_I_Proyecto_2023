package Personas;
import Pedidos.Express;

/**
 * Clase ServicioExpress que representa un servicio de entrega express.
 */
public class ServicioExpress extends Persona {
    /**
     * Medio de transporte utilizado para el servicio express.
     */
    public MedioTransporte medioTransporte;

    /**
     * Detalles relacionados con el servicio express.
     */
    public Express express;

    /**
     * Cantidad de entregas express realizadas.
     */
    private short cantidadExpress;

    /**
     * Crea un objeto Servicio Express con la informacion especificada.
     *
     * @param nombre   El nombre del servicio express.
     * @param cedula   El número de cedula asociado al servicio.
     * @param telefonos Los números de telefono de contacto del servicio.
     * @param placa    La placa del medio de transporte utilizado para el servicio express.
     * @param tipo     El tipo de medio de transporte utilizado para el servicio express.
     * @param detalles Detalles del medio de transporte utilizado para el servicio express.
     */
    public ServicioExpress(String nombre, int cedula, int telefonos, String placa, String tipo, String detalles) 
    {
        super(nombre, cedula, telefonos);
        this.medioTransporte = new MedioTransporte(placa, tipo, detalles);
    }

    /**
     * metodo para marcar que el producto ha sido entregado.
     *
     * @return true si el producto ha sido entregado con exito, de lo contrario, false.
     */
    public boolean marcarEntregado() 
    {
        // Implementación del metodo
        return true;
    }

    /**
     * Aumenta la cantidad de entregas express realizadas en 1.
     */
    public void anadirEntregado(){
        this.cantidadExpress += 1;
    }


    /**
     * Obtiene el medio de transporte utilizado para el servicio express.
     *
     * @return El medio de transporte utilizado para el servicio express.
     */
    public MedioTransporte getMedioTransporte() {
        return medioTransporte;
    }

    /**
     * Establece el medio de transporte utilizado para el servicio express.
     *
     * @param medioTransporte El medio de transporte a establecer.
     */
    public void setMedioTransporte(MedioTransporte medioTransporte) {
        this.medioTransporte = medioTransporte;
    }

    /**
     * Obtiene los detalles relacionados con el servicio express.
     *
     * @return Los detalles relacionados con el servicio express.
     */
    public Express getExpress() {
        return express;
    }

    /**
     * Establece los detalles relacionados con el servicio express.
     *
     * @param express Los detalles relacionados con el servicio express.
     */
    public void setExpress(Express express) {
        this.express = express;
    }

    /**
     * Obtiene la cantidad de entregas express realizadas.
     *
     * @return La cantidad de entregas express realizadas.
     */
    public short getCantidadExpress() {
        return cantidadExpress;
    }

    /**
     * Establece la cantidad de entregas express realizadas.
     *
     * @param cantidadExpress La cantidad de entregas express a establecer.
     */
    public void setCantidadExpress(short cantidadExpress) {
        this.cantidadExpress = cantidadExpress;
    }
}
