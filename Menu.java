package RestaurantePaquete;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

/**
 * Clase Menu que representa el menu del restaurante.
 */
public class Menu {
    /**
     * Nombre del menu
     */
    private String nombre;

    /**
     * Lista de productos
     */
    public List<Producto> productos = new ArrayList<Producto>();

    /**
     * Crea un objeto menu con el nombre y la lista de productos especificados.
     *
     * @param nombreMenu         El nombre del menu.
     * @param nombreProducto     El nombre del producto.
     * @param categoria          La categoria del producto.
     * @param descripcionGeneral La descripcion general del producto.
     * @param costoIndividual    El costo individual del producto.
     * @param tiempoEstimado     El tiempo estimado de preparacion del producto.
     * @param descuento          El descuento aplicado al producto.
     */
    public Menu(String nombreMenu, String nombreProducto, String categoria, String descripcionGeneral,
            float costoIndividual,
            float tiempoEstimado, float descuento) {
        this.nombre = nombreMenu;
        Producto producto = new Producto(nombreProducto, categoria, descripcionGeneral,
                costoIndividual, tiempoEstimado, descuento);
        this.productos.add(producto);
    }

    /**
     * Imprime el menu del restaurante, mostrando el nombre y los detalles de cada
     * producto.
     *
     * @return Una cadena de texto que representa el menu del restaurante.
     */
    public String imprimirMenu() {
        StringBuilder menu = new StringBuilder();
        menu.append("                                      ").append(nombre).append("\n");
        menu.append("------------------------------------------------------------------------------------\n");

        if (productos != null) {
            for (Producto producto : productos) {
                menu.append("Nombre: ").append(producto.getNombre()).append("\n");
                menu.append("Descripcion: ").append(producto.getDescripcionGeneral()).append("\n");
                menu.append("Costo: ").append(producto.getCostoIndividual()).append(" colones\n");
                menu.append("Tiempo aproximado: ").append(producto.getTiempoEstimado()).append(" minutos\n");
                if (producto.getDescuento() != 0) {
                    menu.append("Descuento: ").append(producto.getDescuento()).append("%\n");
                }
                menu.append("---------------------------------------------------------------------\n");
            }
        } else {
            menu.append("El menu está vacio\n");
        }

        return menu.toString();
    }

    /**
     * Obtiene una lista de productos ordenados por cantidad vendida en orden
     * descendente.
     *
     * @param restaurante El restaurante al que pertenece el menu.
     * @return Una cadena de texto que representa los productos ordenados y el total
     *         de ventas diarias.
     */
    public String obtenerProductosOrdenados(Restaurante restaurante) {
        StringBuilder resultado = new StringBuilder();

        // Ordenar la lista de productos en orden descendente por cantidad
        if (productos != null) {
            Collections.sort(productos, new Comparator<Producto>() {
                @Override
                public int compare(Producto p1, Producto p2) {
                    return Integer.compare(p2.getCantidad(), p1.getCantidad());
                }
            });

            // Construir la cadena de productos ordenados
            for (Producto producto : productos) {
                resultado.append("Producto: ").append(producto.getNombre()).append(", Cantidad: ")
                        .append(producto.getCantidad()).append("\n");
            }
            resultado.append("Total ventas diarias: ").append(restaurante.getTotalVentas()).append("\n");
        }

        return resultado.toString();
    }

    /**
     * Método para agregar un producto al menu.
     *
     * @param nombreProducto     El nombre del producto.
     * @param categoria          La categoria del producto.
     * @param descripcionGeneral La descripcion general del producto.
     * @param costoIndividual    El costo individual del producto.
     * @param tiempoEstimado     El tiempo estimado de preparacion del producto.
     * @param descuento          El descuento aplicado al producto.
     */
    public void agregarProducto(String nombreProducto, String categoria, String descripcionGeneral,
            float costoIndividual,
            float tiempoEstimado, float descuento) {
        Producto producto = new Producto(nombreProducto, categoria, descripcionGeneral,
                costoIndividual, tiempoEstimado, descuento);
        this.productos.add(producto);
    }

    /**
     * Método para buscar un producto del menu por nombre.
     *
     * @param nombre El nombre del producto a buscar.
     * @return El producto encontrado o null si no se encuentra.
     */
    public Producto buscarProducto(String nombre) {
        if (productos != null) {
            List<Producto> productosMenu = productos;

            for (Producto productoMenu : productosMenu) {
                if (productoMenu.getNombre().equals(nombre)) {
                    return productoMenu;
                }
            }
        }
        return null;
    }

    /**
     * Elimina un producto del menu del restaurante por su nombre.
     * Si encuentra un producto con el mismo nombre en el menu, lo elimina.
     * @param nombre Nombre del producto
     */
    public void eliminarProducto(String nombre) {
        if (productos != null) {
            List<Producto> productosMenu = productos;

            for (Producto productoMenu : productosMenu) {
                if (productoMenu.getNombre().equals(nombre)) {
                    productos.remove(productoMenu);
                    break;
                }
            }
        }
    }

    /**
     * Obtiene el nombre del restaurante.
     *
     * @return El nombre del restaurante.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del restaurante.
     *
     * @param nombre El nombre del restaurante a establecer.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la lista de productos del menu del restaurante.
     *
     * @return Una lista de productos del menu.
     */
    public List<Producto> getProductos() {
        return productos;
    }

    /**
     * Establece la lista de productos del menu del restaurante.
     *
     * @param productos La lista de productos del menu a establecer.
     */
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

}