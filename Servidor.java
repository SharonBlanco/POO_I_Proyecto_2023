package SocketServidor;

import java.io.*;
import java.net.*;

import Pedidos.ConsumoLocal;
import Pedidos.Express;
import Pedidos.ParaLlevar;
import Personas.Cliente;
import Personas.Direccion;
import Personas.Empleado;
import Personas.ServicioExpress;
import RestaurantePaquete.Restaurante;
import RestaurantePaquete.Producto;

/**
 * Clase Servidor que representa un servidor para gestionar pedidos de un
 * restaurante
 * utilizando sockets.
 */

public class Servidor {
    /**
     * restaurante representa el restaurante 
     * 
     * 
     */
    public static Restaurante restaurante = new Restaurante("El Restaurante", 84166154, "Menu", "Hamburguesa",
            "Comida rapida", "Hamburguesa con queso", 1500, 15, 0);

    /**
     * Metodo principal del servidor.
     *
     * @param args Los argumentos de linea de comandos (no se utilizan en este
     *             caso).
     */
    public static void main(String[] args) {
        // Agregar productos al menu del restaurante
        restaurante.getMenu().agregarProducto("Taco", "Comida rapida",
                "Taco con carne", 1200, 10, 0);
        restaurante.getMenu().agregarProducto("Burrito", "Comida rapida",
                "Burrito de pollo", 2200, 15, 0);
        restaurante.getMenu().agregarProducto("Ensalada", "Ensaladas",
                "De lechuga", 2200, 15, 0);
        restaurante.getMenu().agregarProducto("Fresco Natural", "Bebidas",
                "Limon, carambola y piña", 1000, 5, 0);
        ParaLlevar newParaLlevar1 = new ParaLlevar((byte) 2, false, null);
        newParaLlevar1.anadirProducto(restaurante.getMenu().buscarProducto("Taco"));
        restaurante.getPedidos().add(newParaLlevar1);

        int puerto = 12345;

        try {
            ServerSocket servidorSocket = new ServerSocket(puerto);
            System.out.println("Servidor esperando conexiones en el puerto " + puerto);

            while (true) {
                Socket clienteSocket = servidorSocket.accept();
                System.out.println("Cliente conectado desde " + clienteSocket.getInetAddress());

                // Configurar flujos de entrada y salida
                BufferedReader entrada = new BufferedReader(new InputStreamReader(clienteSocket.getInputStream()));
                PrintWriter salida = new PrintWriter(clienteSocket.getOutputStream(), true);

                // Recibir el primer string (identificador del perfil) del cliente
                byte perfil = Byte.parseByte(entrada.readLine());

                // Perfil es un cliente
                if (perfil == 1) {
                    int cedulaConsulta = Integer.parseInt(entrada.readLine());
                    if (restaurante.buscarCliente(cedulaConsulta) == null) {
                        salida.println(1);

                        int cedula = Integer.parseInt(entrada.readLine());
                        String nombre = entrada.readLine();
                        int telefonos = Integer.parseInt(entrada.readLine());
                        String genero = entrada.readLine();
                        byte edad = Byte.parseByte(entrada.readLine());
                        String provincia = entrada.readLine();
                        String canton = entrada.readLine();
                        String distrito = entrada.readLine();
                        String direccionDetalles = entrada.readLine();

                        Cliente newCliente = new Cliente(nombre, cedula, telefonos, genero, edad, provincia, canton,
                                distrito, direccionDetalles);
                        System.out.println("Cliente registrado: " + newCliente.getNombre());
                        restaurante.registrarCliente(newCliente);
                    } else {
                        salida.println(0);
                    }
                    Cliente newCliente = restaurante.buscarCliente(cedulaConsulta);

                    byte opcion2 = Byte.parseByte(entrada.readLine());

                    // Opciones de pedido
                    switch (opcion2) {
                        case 1:

                            salida.println(restaurante.getMenu().imprimirMenu() + "\n");
                            salida.println();
                            String nombrePedido = entrada.readLine();

                            Producto pedido = restaurante.getMenu().buscarProducto(nombrePedido);

                            short laCantidad = Short.parseShort(entrada.readLine());
                            byte numeroMesa = Byte.parseByte(entrada.readLine());
                            ConsumoLocal newPedido = new ConsumoLocal(laCantidad, false, newCliente, numeroMesa);
                            newPedido.anadirProducto(pedido);
                            if (restaurante.getMenu().buscarProducto(nombrePedido) != null) {
                                restaurante.getMenu().buscarProducto(nombrePedido).setCantidad(
                                        (int) restaurante.getMenu().buscarProducto(nombrePedido).getCantidad()
                                                + (int) laCantidad);
                                newPedido.registrarCostoTotal(restaurante);
                                restaurante.registrarPedido(newPedido);

                                salida.println(
                                        "Pedido consumo local de la mesa: " + newPedido.getNumeroMesa() + "realizado");
                                break;
                            } else {
                                salida.println("Nombre de pedido no valido");
                                break;
                            }

                        case 2:
                            salida.println(restaurante.getMenu().imprimirMenu() + "\n");
                            salida.println();
                            String pedidoExpressNombre = entrada.readLine();

                            Producto pedidoExpress = restaurante.getMenu().buscarProducto(pedidoExpressNombre);

                            short laCantidadPedido = Short.parseShort(entrada.readLine());
                            String provincia1 = entrada.readLine();
                            String canton1 = entrada.readLine();
                            String distrito1 = entrada.readLine();
                            String direccionDetalles1 = entrada.readLine();
                            Direccion direccion = new Direccion(provincia1, canton1, distrito1, direccionDetalles1);
                            Express newExpress = new Express(laCantidadPedido, false, newCliente, direccion);

                            newExpress.anadirProducto(pedidoExpress);
                            newExpress.registrarCostoTotal(restaurante);
                            restaurante.getMenu().buscarProducto(pedidoExpressNombre).setCantidad(
                                    (int) restaurante.getMenu().buscarProducto(pedidoExpressNombre).getCantidad()
                                            + (int) laCantidadPedido);

                            restaurante.registrarPedido(newExpress);

                            salida.println("Pedido para llevar realizado");
                            break;

                        case 3:
                            salida.println(restaurante.getMenu().imprimirMenu() + "\n");
                            salida.println();
                            String pedidoLlevarNombre = entrada.readLine();

                            Producto pedidoLlevar = restaurante.getMenu().buscarProducto(pedidoLlevarNombre);

                            short laCantidadLlevar = Short.parseShort(entrada.readLine());
                            ParaLlevar newParaLlevar = new ParaLlevar(laCantidadLlevar, false, newCliente);

                            newParaLlevar.anadirProducto(pedidoLlevar);
                            newParaLlevar.registrarCostoTotal(restaurante);
                            restaurante.getMenu().buscarProducto(pedidoLlevarNombre).setCantidad(
                                    (int) restaurante.getMenu().buscarProducto(pedidoLlevarNombre).getCantidad()
                                            + (int) laCantidadLlevar);
                            restaurante.registrarPedido(newParaLlevar);

                            System.out.println("Pedido para llevar: " + newParaLlevar.getCantidad());
                            break;

                        case 4:
                            int nombreConsulta = Integer.parseInt(entrada.readLine());

                            salida.println(restaurante.consultarEstadoPedido(nombreConsulta));
                            break;

                        default:
                            System.out.println("Opcion no valida");
                            break;
                    }
                    // Si el perfil es un empleado
                } else if (perfil == 2) {

                    int cedula = Integer.parseInt(entrada.readLine());
                    String nombre = entrada.readLine();
                    int telefonos = Integer.parseInt(entrada.readLine());
                    String tipo = entrada.readLine();
                    Empleado empleado = new Empleado(nombre, cedula, telefonos, tipo, restaurante);
                    if (restaurante.buscarEmpleado(cedula) == null) {
                        restaurante.empleados.add(empleado);
                    }

                    salida.println(restaurante.obtenerPedidos() + "\n");
                    System.out.println("Empleado: " + empleado.getNombre());
                    byte numeroPedidoSeleccionado = Byte.parseByte(entrada.readLine());
                    restaurante.trasladarPedidoPreparacion(numeroPedidoSeleccionado);

                    byte numeroFinalizacion = Byte.parseByte(entrada.readLine());

                    restaurante.trasladarPedidoListo();
                    salida.println("Pedido Finalizado");

                    // Si el perfil es un servicio express
                } else if (perfil == 3) {
                    salida.println(restaurante.imprimirPedidosExpress() + "\n");
                    salida.println();
                    int cedula = Integer.parseInt(entrada.readLine());
                    String nombre = entrada.readLine();
                    int telefonos = Integer.parseInt(entrada.readLine());
                    String placa = entrada.readLine();
                    String tipo = entrada.readLine();
                    String detalles = entrada.readLine();
                    ServicioExpress newServicioExpress = new ServicioExpress(nombre, cedula, telefonos, placa, tipo,
                            detalles);
                    System.out.println("Servicio express: " + newServicioExpress);

                    newServicioExpress.anadirEntregado();
                    if (restaurante.buscarServicioExpress(cedula) == null) {
                        restaurante.servicioExpress.add(newServicioExpress);
                    }

                    byte numeroPedidoSeleccionado = Byte.parseByte(entrada.readLine());
                    restaurante.getPedidos().get(numeroPedidoSeleccionado - 1).finalizarPedidoTotal();

                    byte numeroFinalizacion = Byte.parseByte(entrada.readLine());
                    restaurante.getPedidosExpress().get(numeroPedidoSeleccionado - 1).finalizarPedidoTotal();
                    restaurante.getPedidosExpress().get(numeroPedidoSeleccionado - 1).registrarTiempoTotal();
                    restaurante.getPedidosExpressEntregados()
                            .add(restaurante.getPedidosExpress().get(numeroPedidoSeleccionado - 1));
                    restaurante.getPedidosExpress().remove(numeroPedidoSeleccionado - 1);

                    salida.println("Pedido Finalizado");
                } else if (perfil == 4) {
                    byte opcion = Byte.parseByte(entrada.readLine());
                    switch (opcion) {
                        case 1:
                            salida.println(restaurante.getMenu().obtenerProductosOrdenados(restaurante) + "\n");
                            salida.println();
                        case 2:
                            salida.println(restaurante.imprimirServiciosExpressOrdenados() + "\n");
                            salida.println();
                    }
                }

                // Cerrar la conexion con el cliente
                clienteSocket.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}