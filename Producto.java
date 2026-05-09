package RestaurantePaquete;

/**
 * Clase Producto que representa un producto.
 */
public class Producto {
    /**
     * Nombre del producto.
     */
    private String nombre;

    /**
     * del producto.
     */
    private String categoria;

    /**
     * descripcion general del producto.
     */
    private String descripcionGeneral;

    /**
     * Cantidad disponible del producto.
     */
    private int cantidad;

    /**
     * Costo individual del producto.
     */
    private float costoIndividual;

    /**
     * Tiempo estimado de preparacion del producto en minutos.
     */
    private float tiempoEstimado;

    /**
     * Descuento aplicado al producto.
     */
    private float descuento;

    /**
     * Crea un objeto Producto con la información especificada.
     *
     * @param nombre             El nombre del producto.
     * @param categoria del producto.
     * @param descripcionGeneral La descripcion general del producto.
     * @param costoIndividual    El costo individual del producto.
     * @param tiempoEstimado     El tiempo estimado para preparar el producto en
     *                           minutos.
     * @param descuento          El descuento aplicable al producto.
     */
    public Producto(String nombre, String categoria, String descripcionGeneral, float costoIndividual,
            float tiempoEstimado, float descuento) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcionGeneral = descripcionGeneral;
        this.costoIndividual = costoIndividual;
        this.tiempoEstimado = tiempoEstimado;
        this.descuento = descuento;
    }

    /**
     * Metodo para agregar una cantidad disponible del producto.
     *
     * @param cantidad La cantidad disponible a agregar.
     */
    public void anadirCantidad(int cantidad) {
        this.cantidad += cantidad;
    }

    /**
     * Obtiene el nombre del producto.
     *
     * @return El nombre del producto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del producto.
     *
     * @param nombre El nombre del producto a establecer.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la categoria  del producto.
     *
     * @return La categoria del producto.
     */
    public String getcategoria() {
        return categoria;
    }

    /**
     * Establece la del producto.
     *
     * @param categoria del producto a establecer.
     */
    public void setcategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Obtiene la descripcion general del producto.
     *
     * @return La descripcion general del producto.
     */
    public String getDescripcionGeneral() {
        return descripcionGeneral;
    }

    /**
     * Establece la descripcion general del producto.
     *
     * @param descripcionGeneral La descripcion general del producto a establecer.
     */
    public void setDescripcionGeneral(String descripcionGeneral) {
        this.descripcionGeneral = descripcionGeneral;
    }

    /**
     * Obtiene la cantidad disponible del producto.
     *
     * @return La cantidad disponible del producto.
     */
    public int getCantidad() {
        return cantidad;
    }

    /**
     * Establece la cantidad disponible del producto.
     *
     * @param cantidad La cantidad disponible del producto a establecer.
     */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Obtiene el costo individual del producto.
     *
     * @return El costo individual del producto.
     */
    public float getCostoIndividual() {
        return costoIndividual;
    }

    /**
     * Establece el costo individual del producto.
     *
     * @param costoIndividual El costo individual del producto a establecer.
     */
    public void setCostoIndividual(float costoIndividual) {
        this.costoIndividual = costoIndividual;
    }

    /**
     * Obtiene el tiempo estimado de preparacion del producto.
     *
     * @return El tiempo estimado de preparacion del producto en minutos.
     */
    public float getTiempoEstimado() {
        return tiempoEstimado;
    }

    /**
     * Establece el tiempo estimado de preparacion del producto.
     *
     * @param tiempoEstimado El tiempo estimado de preparacion del producto en
     *                       minutos.
     */
    public void setTiempoEstimado(float tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }

    /**
     * Establece el descuento aplicado al producto.
     *
     * @param descuento El descuento aplicado al producto a establecer.
     */
    public void setDescuento(float descuento) {
        this.descuento = descuento;
    }
    /**
     * Obtiene el descuento aplicado al producto.
     *
     * @return El descuento aplicado al producto.
     */
    public float getDescuento() {
        return descuento;
    }

    
}
