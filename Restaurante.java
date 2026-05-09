package RestaurantePaquete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import Pedidos.Pedido;
import Personas.Cliente;
import Personas.Empleado;
import Pedidos.ConsumoLocal;
import Pedidos.Express;
import Pedidos.ParaLlevar;
import Personas.ServicioExpress;

/**
 * Clase Restaurante que representa un restaurante.
 */
public class Restaurante {
    /**
     * Nombre del restaurante.
     */
    private String nombre;

    /**
     * numero de contacto del restaurante.
     */
    private int contacto;

    /**
     * menu del restaurante.
     */
    private Menu menu;

    /**
     * Total de ventas del restaurante.
     */
    private float totalVentas;

    /**
     * Lista de empleados del restaurante.
     */
    public List<Empleado> empleados = new ArrayList<Empleado>();

    /**
     * Lista de pedidos del restaurante.
     */
    public List<Pedido> pedidos = new ArrayList<Pedido>();

    /**
     * Lista de pedidos en proceso del restaurante.
     */
    public List<Pedido> pedidosEnproceso = new ArrayList<Pedido>();

    /**
     * Lista de pedidos listos para servir del restaurante.
     */
    public List<Pedido> pedidosListos = new ArrayList<Pedido>();

    /**
     * Lista de pedidos express del restaurante.
     */
    public List<Express> pedidosExpress = new ArrayList<Express>();

    /**
     * Lista de pedidos express entregados del restaurante.
     */
    public List<Express> pedidosExpressEntregados = new ArrayList<Express>();

    /**
     * Lista de clientes del restaurante.
     */
    public List<Cliente> clientes = new ArrayList<Cliente>();

    /**
     * Lista de servicios express del restaurante.
     */
    public List<ServicioExpress> servicioExpress = new ArrayList<ServicioExpress>();

    /**
     * Crea un objeto Restaurante con la información especificada.
     *
     * @param nombre             El nombre del restaurante.
     * @param contacto           El numero de contacto del restaurante.
     * @param nombreMenu         El nombre del menu del restaurante.
     * @param nombreProducto     El nombre del producto del menu.
     * @param categoria          La categoria del producto del menu.
     * @param descripcionGeneral La descripción general del producto del menu.
     * @param costoIndividual    El costo individual del producto del menu.
     * @param tiempoEstimado     El tiempo estimado de preparación del producto del
     *                           menu.
     * @param descuento          El descuento aplicable al producto del menu.
     */
    public Restaurante(String nombre, int contacto, String nombreMenu, String nombreProducto, String categoria,
            String descripcionGeneral, float costoIndividual,
            float tiempoEstimado, float descuento) {
        this.nombre = nombre;
        this.contacto = contacto;
        Menu newMenu = new Menu(nombreMenu, nombreProducto, categoria, descripcionGeneral, costoIndividual,
                tiempoEstimado, descuento);
        this.menu = newMenu;
    }

    /**
     * Consulta el estado de un pedido realizado por un cliente en el restaurante.
     *
     * @param cedula El numero de Cedula del cliente que realizó el pedido.
     * @return Un mensaje que indica el estado del pedido del cliente, como "Su
     *         pedido se acaba de registrar, aún no esta preparándose".
     *         Si no se encuentra ningun pedido para el cliente, se devuelve "No se
     *         encontraron pedidos para este cliente.".
     */
    public String consultarEstadoPedido(int cedula) {
        if (this.pedidos != null) {
            // Comprobar si el pedido se ha registrado pero aún no se esta preparando
            for (Pedido pedido : this.pedidos) {
                if (pedido.getCliente() != null && pedido.getCliente().getCedula() == cedula) {
                    return "Su pedido se acaba de registrar, aún no esta preparándose";
                }
            }
        }

        if (this.pedidosEnproceso != null) {
            // Comprobar si el pedido esta en proceso de preparación
            for (Pedido pedidoEnProceso : this.pedidosEnproceso) {
                if (pedidoEnProceso.getCliente() != null && pedidoEnProceso.getCliente().getCedula() == cedula) {
                    return "Su pedido aún se esta preparando";
                }
            }
        }

        if (this.pedidosListos != null) {
            // Comprobar si el pedido esta listo para ser entregado
            StringBuilder listaExpress = new StringBuilder("Pedido consultado\n");
            for (Pedido pedidolisto : this.pedidosListos) {
                if (pedidolisto.getCliente() != null && pedidolisto.getCliente().getCedula() == cedula) {
                    listaExpress.append("Cliente: ").append(pedidolisto.getCliente().getNombre()).append("\n");
                    // Agregar mas detalles del pedido si es necesario
                    return listaExpress.toString();
                }
            }
        }

        if (this.pedidosExpress != null) {
            // Comprobar si el pedido express esta siendo entregado
            for (Pedido pedidoExpress : this.pedidosExpress) {
                if (pedidoExpress.getCliente() != null && pedidoExpress.getCliente().getCedula() == cedula) {
                    return "Su pedido ya esta preparado, esta siendo entregado";
                }
            }
        }

        if (this.pedidosExpressEntregados != null) {
            // Comprobar si el pedido express ha sido entregado
            StringBuilder listaExpress2 = new StringBuilder("Pedido consultado\n");
            for (Pedido pedidoExpressEntregado : this.pedidosExpressEntregados) {
                if (pedidoExpressEntregado.getCliente() != null
                        && pedidoExpressEntregado.getCliente().getCedula() == cedula) {
                    listaExpress2.append("Cliente: ").append(pedidoExpressEntregado.getCliente().getNombre())
                            .append("\n");
                    // Agregar mas detalles del pedido si es necesario
                    return listaExpress2.toString();
                }
            }
        }

        // Si no se encuentra ningun pedido para el cliente, puedes devolver un mensaje
        // predeterminado.
        return "No se encontraron pedidos para este cliente.";
    }

    /**
     * Registra un servicio de entrega express en el restaurante.
     *
     * @param servicioExpress El servicio de entrega express que se desea registrar.
     */
    public void registrarServicioExpress(ServicioExpress servicioExpress) {
        this.servicioExpress.add(servicioExpress);
    }

    /**
     * Traslada un pedido de la lista de pedidos al estado de preparación.
     *
     * @param indice El indice del pedido a trasladar, comenzando desde 1.
     */
    public void trasladarPedidoPreparacion(byte indice) {
        // Resta 1 al indice para ajustarlo a la posición en la lista.
        indice = (byte) (indice - 1);

        // Mueve el pedido de la lista de pedidos a la lista de pedidos en proceso.
        this.pedidosEnproceso.add(this.pedidos.get(indice));
        this.pedidos.remove(indice);
    }

    /**
     * Imprime los servicios de entrega express ordenados por la cantidad de envios
     * realizados,
     * mostrando el nombre del servicio y la cantidad de envios correspondiente.
     *
     * @return Una cadena que representa los servicios de entrega express ordenados
     *         por cantidad de envios.
     */

    public String imprimirServiciosExpressOrdenados() {
        StringBuilder resultado = new StringBuilder();

        // Ordenar la lista de servicios express en orden descendente por
        // cantidadExpress
        if (servicioExpress != null) {
            Collections.sort(servicioExpress, new Comparator<ServicioExpress>() {
                @Override
                public int compare(ServicioExpress s1, ServicioExpress s2) {
                    return Integer.compare(s2.getCantidadExpress(), s1.getCantidadExpress());
                }
            });

            // Construir la cadena de servicios express ordenados
            resultado.append("Servicios Express Ordenados por Cantidad:\n");
            for (ServicioExpress servicio : servicioExpress) {
                resultado.append("Nombre:  ").append(servicio.getNombre()).append(", Cantidad envios: ")
                        .append(servicio.getCantidadExpress()).append("\n");
            }
        }

        return resultado.toString();
    }

    /**
     * Traslada el pedido en proceso mas reciente a la lista de pedidos listos una
     * vez que este finalizado.
     * Si el pedido trasladado es de tipo Express, se registra el tiempo de
     * preparación y se agrega a la lista de pedidos Express.
     * Si el pedido trasladado es de otro tipo, se registra el tiempo de preparación
     * y el tiempo total de entrega,
     * y se agrega a la lista de pedidos listos.
     * Si no hay pedidos en proceso para trasladar, se muestra un mensaje indicando
     * que no hay pedidos en proceso.
     */
    public void trasladarPedidoListo() {
        if (!this.pedidosEnproceso.isEmpty()) {
            byte indice = (byte) (this.pedidosEnproceso.size() - 1);
            Pedido removedPedido = this.pedidosEnproceso.get(indice);
            if (removedPedido instanceof Express) {
                removedPedido.finalizarPedido();
                removedPedido.registrarTiempoPreparacion();
                this.pedidosExpress.add((Express) removedPedido);
            } else {
                removedPedido.finalizarPedido();
                removedPedido.registrarTiempoPreparacion();
                removedPedido.finalizarPedidoTotal();
                removedPedido.registrarTiempoTotal();
                this.pedidosListos.add(removedPedido);
            }
            this.pedidosEnproceso.remove(indice);
        } else {
            System.out.println("No hay pedidos en proceso para trasladar.");
        }
    }

    /**
     * Genera una cadena de texto que muestra la lista de pedidos Express
     * registrados en el restaurante.
     * Para cada pedido Express, se incluye el numero de pedido, el nombre del
     * producto, el nombre del cliente
     * y la direccion de entrega.
     *
     * @return Una cadena que contiene la lista de pedidos Express o un mensaje
     *         indicando que no hay pedidos Express disponibles.
     */

    public String imprimirPedidosExpress() {
        if (pedidosExpress != null) {
            StringBuilder listaExpress = new StringBuilder("Lista de Pedidos Express:\n");
            for (int i = 0; i < pedidosExpress.size(); i++) {
                Express express = pedidosExpress.get(i);
                listaExpress.append("Numero ").append(i + 1).append("\n");
                listaExpress.append("Producto: " + express.getProductos().get(0).getNombre());
                listaExpress.append("\n");
                listaExpress.append("Cliente: " + express.getCliente().getNombre());
                listaExpress.append("\n");
                listaExpress.append("direccion: " + express.getDireccion().provincia + " ," +
                        express.getDireccion().canton + " ," + express.getDireccion().distrito + " ,"
                        + express.getDireccion().detallesDireccion);
                listaExpress.append("\n");
            }
            return listaExpress.toString();
        }
        return "No hay pedidos express disponibles";
    }

    /**
     * Registra un empleado en el restaurante. El empleado se agrega a la lista de
     * empleados del restaurante.
     *
     * @param empleado El empleado a registrar en el restaurante.
     */
    public void registrarEmpleado(Empleado empleado) {
        this.empleados.add(empleado);
    }

    /**
     * Registra un pedido en el restaurante. El pedido se agrega a la lista de
     * pedidos del restaurante.
     *
     * @param pedido El pedido a registrar en el restaurante.
     */
    public void registrarPedido(Pedido pedido) {
        this.pedidos.add(pedido);
    }

    /**
     * Registra un pedido Express en el restaurante. El pedido Express se agrega a
     * la lista de pedidos Express del restaurante.
     *
     * @param pedido El pedido Express a registrar en el restaurante.
     */
    public void registrarPedidoExpress(Express pedido) {
        this.pedidosExpress.add(pedido);
    }

    /**
     * Busca un cliente en la lista de clientes del restaurante por su numero de
     * Cedula.
     *
     * @param cedula El numero de Cedula del cliente a buscar.
     * @return El cliente encontrado o null si no se encontro ningun cliente con la
     *         Cedula especificada.
     */
    public Cliente buscarCliente(int cedula) {
        for (Cliente cliente : this.clientes) {
            if (cliente.getCedula() == cedula) {
                return cliente;
            }
        }
        return null;
    }

    /**
     * Busca un empleado en la lista de empleados del restaurante por su numero de
     * Cedula.
     *
     * @param cedula El numero de Cedula del empleado a buscar.
     * @return El empleado encontrado o null si no se encontro ningun empleado con
     *         la Cedula especificada.
     */
    public Empleado buscarEmpleado(int cedula) {
        for (Empleado empleado : this.empleados) {
            if (empleado.getCedula() == cedula) {
                return empleado;
            }
        }
        return null;
    }

    /**
     * Busca un servicio express en la lista de servicios express del restaurante
     * por el numero de Cedula del servicio.
     *
     * @param cedula El numero de Cedula del servicio express a buscar.
     * @return El servicio express encontrado o null si no se encontro ningún
     *         servicio express con la Cedula especificada.
     */
    public ServicioExpress buscarServicioExpress(int cedula) {
        for (ServicioExpress servicioExpress : this.servicioExpress) {
            if (servicioExpress.getCedula() == cedula) {
                return servicioExpress;
            }
        }
        return null;
    }

    /**
     * Registra un cliente en la lista de clientes del restaurante.
     *
     * @param cliente El cliente a registrar.
     */
    public void registrarCliente(Cliente cliente) {
        this.clientes.add(cliente);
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
     * Obtiene una lista de pedidos registrados en el restaurante, incluyendo su
     * numero, cantidad y tipo.
     *
     * @return Una cadena de texto que contiene la lista de pedidos registrados.
     */

    public String obtenerPedidos() {
        StringBuilder listaPedidos = new StringBuilder("Lista de Pedidos:\n");

        // Itera a través de la lista de pedidos y agrega cada uno con su numero y tipo
        // al StringBuilder
        for (int i = 0; i < pedidos.size(); i++) {
            Pedido pedido = pedidos.get(i);
            String tipoPedido = "";

            // Determina el tipo de pedido
            if (pedido instanceof ConsumoLocal) {
                tipoPedido = "Consumo Local";
            } else if (pedido instanceof Express) {
                tipoPedido = "Express";
            } else if (pedido instanceof ParaLlevar) {
                tipoPedido = "Para llevar";
            }

            listaPedidos.append("Pedido ").append(i + 1).append("         :Cantidad ").append(pedido.getCantidad())
                    .append("             Producto ").append(pedido.getProductos().get(0).getNombre()).append("\n");
        }

        return listaPedidos.toString();
    }

    /**
     * Establece el nombre del restaurante.
     * 
     * @param nombre El nombre del restaurante a establecer.
     */
    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    /**
     * Establece el numero de contacto del restaurante.
     * 
     * @param contacto El numero de contacto del restaurante a establecer.
     */
    public void setContacto(final int contacto) {
        this.contacto = contacto;
    }

    /**
     * Obtiene el numero de contacto del restaurante.
     * 
     * @return El numero de contacto del restaurante.
     */
    public int getContacto() {
        return contacto;
    }

    /**
     * Obtiene el menu del restaurante.
     * 
     * @return El menu del restaurante.
     */
    public Menu getMenu() {
        return menu;
    }

    /**
     * Establece el menu del restaurante.
     * 
     * @param menu El menu del restaurante a establecer.
     */
    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    /**
     * Obtiene la lista de empleados asociados al restaurante.
     * 
     * @return Una lista de empleados.
     */
    public List<Empleado> getEmpleados() {
        return empleados;
    }

    /**
     * Establece la lista de empleados asociados al restaurante.
     * 
     * @param empleados La lista de empleados a establecer.
     */
    public void setEmpleados(List<Empleado> empleados) {
        this.empleados = empleados;
    }

    /**
     * Obtiene la lista de pedidos realizados en el restaurante.
     * 
     * @return Una lista de pedidos.
     */
    public List<Pedido> getPedidos() {
        return pedidos;
    }

    /**
     * Establece la lista de pedidos realizados en el restaurante.
     * 
     * @param pedidos La lista de pedidos a establecer.
     */
    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    /**
     * Obtiene el total de ventas del restaurante.
     * 
     * @return El total de ventas del restaurante.
     */
    public float getTotalVentas() {
        return totalVentas;
    }

    /**
     * Establece el total de ventas del restaurante.
     * 
     * @param totalVentas El total de ventas del restaurante a establecer.
     */
    public void setTotalVentas(float totalVentas) {
        this.totalVentas = totalVentas;
    }

    /**
     * Obtiene la lista de pedidos en proceso del restaurante.
     * 
     * @return Una lista de pedidos en proceso.
     */
    public List<Pedido> getPedidosEnproceso() {
        return pedidosEnproceso;
    }

    /**
     * Establece la lista de pedidos en proceso del restaurante.
     * 
     * @param pedidosEnproceso La lista de pedidos en proceso a establecer.
     */
    public void setPedidosEnproceso(List<Pedido> pedidosEnproceso) {
        this.pedidosEnproceso = pedidosEnproceso;
    }

    /**
     * Obtiene la lista de pedidos listos del restaurante.
     * 
     * @return Una lista de pedidos listos.
     */
    public List<Pedido> getPedidosListos() {
        return pedidosListos;
    }

    /**
     * Establece la lista de pedidos listos del restaurante.
     * 
     * @param pedidosListos La lista de pedidos listos a establecer.
     */
    public void setPedidosListos(List<Pedido> pedidosListos) {
        this.pedidosListos = pedidosListos;
    }

    /**
     * Obtiene la lista de pedidos Express del restaurante.
     * 
     * @return Una lista de pedidos Express.
     */
    public List<Express> getPedidosExpress() {
        return pedidosExpress;
    }

    /**
     * Establece la lista de pedidos Express del restaurante.
     * 
     * @param pedidosExpress La lista de pedidos Express a establecer.
     */
    public void setPedidosExpress(List<Express> pedidosExpress) {
        this.pedidosExpress = pedidosExpress;
    }

    /**
     * Obtiene la lista de pedidos Express entregados del restaurante.
     * 
     * @return Una lista de pedidos Express entregados.
     */
    public List<Express> getPedidosExpressEntregados() {
        return pedidosExpressEntregados;
    }

    /**
     * Establece la lista de pedidos Express entregados del restaurante.
     * 
     * @param pedidosExpressEntregados La lista de pedidos Express entregados a
     *                                 establecer.
     */
    public void setPedidosExpressEntregados(List<Express> pedidosExpressEntregados) {
        this.pedidosExpressEntregados = pedidosExpressEntregados;
    }

    /**
     * Obtiene la lista de clientes del restaurante.
     * 
     * @return Una lista de clientes.
     */
    public List<Cliente> getClientes() {
        return clientes;
    }

    /**
     * Establece la lista de clientes del restaurante.
     * 
     * @param clientes La lista de clientes a establecer.
     */
    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    /**
     * Obtiene la lista de servicios Express del restaurante.
     * 
     * @return Una lista de servicios Express.
     */
    public List<ServicioExpress> getServicioExpress() {
        return servicioExpress;
    }

    /**
     * Establece la lista de servicios Express del restaurante.
     *
     * @param servicioExpress La lista de servicios Express a establecer.
     */
    public void setServicioExpress(List<ServicioExpress> servicioExpress) {
        this.servicioExpress = servicioExpress;
    }

}
