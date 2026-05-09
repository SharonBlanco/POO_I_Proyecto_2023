package SocketCliente;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import SocketServidor.main;

/**
 * Clase ClienteSockets que representa un cliente para interactuar con un
 * servidor mediante sockets.
 */
public class ClienteSockets {

    /**
     * Metodo principal para la ejecución del cliente.
     *
     * @param args Los argumentos de línea de comandos (no se utilizan en este
     *             caso).
     */
    public static void main(String[] args) {
        String servidorIP = "127.0.0.1";
        int puerto = 12345;
        Scanner scanner = new Scanner(System.in);

        try {
            Socket clienteSocket = new Socket(servidorIP, puerto);
            System.out.println("Conectado al servidor en " + servidorIP + ":" + puerto);

            // Configurar flujos de entrada y salida
            BufferedReader entrada = new BufferedReader(new InputStreamReader(clienteSocket.getInputStream()));
            PrintWriter salida = new PrintWriter(clienteSocket.getOutputStream(), true);

            // Enviar el primer string (identificador del pedido) al servidor
            System.out.println(
                    "Cliente seleccione el tipo de perfil \n1.Cliente \n2.Empleado \n3.Servicio Express \n4.Opciones administrativas");
            byte perfil = scanner.nextByte();
            salida.println(perfil);

            if (perfil == 1) {
                String codigoLimpiar = "\u001b[H\u001b[2J";

                System.out.println("Ingrese su numero de cedula");
                int cedulaConsulta = scanner.nextInt();

                salida.println(cedulaConsulta);
                // Leer la Opcion de perfin
                if (entrada.readLine().equals("1")) {
                    System.out.println(codigoLimpiar);

                    // Imprimir el formulario
                    main.printTo(1, 5, "Registro de Clientes:");
                    main.printTo(3, 5, "Cedula:");
                    main.printTo(4, 5, "Nombre:");
                    main.printTo(5, 5, "Telefono:");
                    main.printTo(6, 5, "Genero:");
                    main.printTo(7, 5, "Edad:");
                    main.printTo(8, 5, "Provincia:");
                    main.printTo(9, 5, "Canton:");
                    main.printTo(10, 5, "Distrito:");
                    main.printTo(11, 5, "Direccion exacta:");
                    main.moveTo(3, 13);
                    scanner.nextLine();

                    int cedula = scanner.nextInt();
                    scanner.nextLine();
                    main.moveTo(4, 13);
                    String nombre = scanner.next();
                    scanner.nextLine();
                    main.moveTo(5, 15);
                    int telefonos = scanner.nextInt();
                    scanner.nextLine();
                    main.moveTo(6, 13);
                    String genero = scanner.next();
                    scanner.nextLine();
                    main.moveTo(7, 11);
                    byte edad = scanner.nextByte();
                    scanner.nextLine();
                    main.moveTo(8, 16);
                    String provincia = scanner.next();
                    scanner.nextLine();
                    main.moveTo(9, 13);
                    String canton = scanner.next();
                    scanner.nextLine();
                    main.moveTo(10, 15);
                    String distrito = scanner.next();
                    scanner.nextLine();
                    main.moveTo(11, 30);
                    String direccionDetalles = scanner.next();
                    scanner.nextLine();

                    // Enviar datos al servidor
                    salida.println(cedula);
                    salida.println(nombre);
                    salida.println(telefonos);
                    salida.println(genero);
                    salida.println(edad);
                    salida.println(provincia);
                    salida.println(canton);
                    salida.println(distrito);
                    salida.println(direccionDetalles);
                }

                System.out.println(
                        "Cliente seleccione el tipo de pedido, \n1. Consumo Local, \n2.Express, \n3.Para llevar, \n4.Consultar pedido\n");
                byte opcion2 = scanner.nextByte();
                salida.println(opcion2);
                Scanner serverInput = new Scanner(clienteSocket.getInputStream());

                // Opcion de pedidos
                switch (opcion2) {
                    case 1:
                        while (serverInput.hasNextLine()) {
                            String menuLine = serverInput.nextLine();
                            if (menuLine.isEmpty()) {
                                break; // Exit when an empty line is encountered
                            }
                            System.out.println(menuLine);
                        }
                        // Ingresar datos del pedido
                        System.out.print("Ingrese el nombre del pedido : ");
                        String pedido = scanner.next();
                        scanner.nextLine();
                        System.out.print("Ingrese la cantidad: ");
                        short laCantidad = scanner.nextShort();
                        scanner.nextLine();
                        System.out.print("El numero de mesa: ");
                        byte numeroMesa = scanner.nextByte();
                        scanner.nextLine();

                        // Enviar los datos al servidor
                        salida.println(pedido);
                        salida.println(laCantidad);
                        salida.println(numeroMesa);

                        System.out.println(entrada.readLine());
                        break;

                    case 2:
                        while (serverInput.hasNextLine()) {
                            String menuLine = serverInput.nextLine();
                            if (menuLine.isEmpty()) {
                                break; // Exit when an empty line is encountered
                            }
                            System.out.println(menuLine);

                        }
                        // Ingresar datos del pedido
                        System.out.print("Ingrese el nombre del pedido : ");
                        String pedidoExpress = scanner.next();
                        System.out.print("Ingrese la cantidad: ");
                        short laCantidadPedido = scanner.nextShort();
                        scanner.nextLine();
                        System.out.println(codigoLimpiar);

                        main.printTo(1, 5, "Provincia:");
                        main.printTo(2, 5, "Canton:");
                        main.printTo(3, 5, "Distrito:");
                        main.printTo(4, 5, "Dirección exacta:");

                        main.moveTo(1, 15);
                        String provincia1 = scanner.nextLine();
                        main.moveTo(2, 13);
                        String canton1 = scanner.nextLine();
                        main.moveTo(3, 15);
                        String distrito1 = scanner.nextLine();
                        main.moveTo(4, 23);
                        String direccionDetalles1 = scanner.nextLine();

                        // Enviar los datos al servidor
                        salida.println(pedidoExpress);
                        salida.println(laCantidadPedido);
                        salida.println(provincia1);
                        salida.println(canton1);
                        salida.println(distrito1);
                        salida.println(direccionDetalles1);

                        System.out.println(entrada.readLine());
                        break;

                    case 3:
                        while (serverInput.hasNextLine()) {
                            String menuLine = serverInput.nextLine();
                            if (menuLine.isEmpty()) {
                                break; // Exit when an empty line is encountered
                            }
                            System.out.println(menuLine);
                        }

                        // Ingresar datos del pedido
                        System.out.print("Ingrese el nombre del pedido : ");
                        String pedidoLlevar = scanner.next();
                        System.out.print("Ingrese la cantidad: ");
                        short laCantidadLlevar = scanner.nextShort();
                        salida.println(pedidoLlevar);
                        salida.println(laCantidadLlevar);

                        System.out.println(entrada.readLine());
                        break;

                    case 4:
                        // Ingresar la cedula
                        System.out.println("Ingrese su numero de cedula");
                        int nombreConsulta = scanner.nextInt();
                        scanner.nextLine();
                        salida.println(nombreConsulta);
                        while (serverInput.hasNextLine()) {
                            String menuLine = serverInput.nextLine();
                            if (menuLine.isEmpty()) {
                                break; // Exit when an empty line is encountered
                            }
                            System.out.println(menuLine);
                        }

                        break;

                    default:
                        System.out.println("Opcion no valida");
                }
                // Opcion perfil dos
            } else if (perfil == 2) {

                String codigoLimpiar = "\u001b[H\u001b[2J";
                System.out.println(codigoLimpiar);

                // Imprimir el formulario del empleado
                main.printTo(1, 5, "Registro de Empleados:");
                main.printTo(3, 5, "Cedula:");
                main.printTo(4, 5, "Nombre:");
                main.printTo(5, 5, "Telefono:");
                main.printTo(6, 5, "Tipo:");

                main.moveTo(3, 13);
                int cedula = scanner.nextInt();
                scanner.nextLine();
                main.moveTo(4, 13);
                String nombre = scanner.nextLine();
                main.moveTo(5, 15);
                int telefonos = scanner.nextInt();
                scanner.nextLine();
                main.moveTo(6, 11);
                String tipo = scanner.nextLine();

                // Enviar los datos al servidor
                salida.println(cedula);
                salida.println(nombre);
                salida.println(telefonos);
                salida.println(tipo);

                Scanner serverInput = new Scanner(clienteSocket.getInputStream());
                while (serverInput.hasNextLine()) {
                    String pedidos = serverInput.nextLine();
                    if (pedidos.isEmpty()) {
                        break; // Exit when an empty line is encountered
                    }
                    System.out.println(pedidos);
                }

                // Pedir la Opcion de elección de pedidos
                System.out.print("Ingrese el pedido que desea completar");
                byte pedidoSeleccionado = scanner.nextByte();
                scanner.nextLine();
                System.out.print("Ingrese cualquier tecla para indicar que el pedido ha sido finalizado");

                byte marcarFinalizado = scanner.nextByte();
                scanner.nextLine();
                salida.println(pedidoSeleccionado);
                salida.println(marcarFinalizado);

            } else if (perfil == 3) {

                String codigoLimpiar = "\u001b[H\u001b[2J";
                System.out.println(codigoLimpiar);

                // Imprimir formulario del servicio express
                main.printTo(1, 5, "Registro de Servidores Express:");
                main.printTo(3, 5, "Cedula:");
                main.printTo(4, 5, "Nombre:");
                main.printTo(5, 5, "Telefono:");
                main.printTo(6, 5, "Tipo:");
                main.printTo(7, 5, "Placa:");
                main.printTo(8, 5, "Detalles:");

                main.moveTo(3, 13);
                int cedula = scanner.nextInt();
                scanner.nextLine();
                main.moveTo(4, 13);
                String nombre = scanner.nextLine();
                main.moveTo(5, 15);
                int telefonos = scanner.nextInt();
                scanner.nextLine();
                main.moveTo(6, 11);
                String placa = scanner.nextLine();
                main.moveTo(7, 12);
                String tipo = scanner.nextLine();
                main.moveTo(8, 15);
                String detalles = scanner.nextLine();

                // Enviar los datos al servidor
                salida.println(cedula);
                salida.println(nombre);
                salida.println(telefonos);
                salida.println(placa);
                salida.println(tipo);
                salida.println(detalles);

                Scanner serverInput = new Scanner(clienteSocket.getInputStream());
                while (serverInput.hasNextLine()) {
                    String menuLine = serverInput.nextLine();
                    if (menuLine.isEmpty()) {
                        break; // Exit when an empty line is encountered
                    }
                    System.out.println(menuLine);
                }

                // Pedir la Opcion de elección de pedidos
                System.out.print("Ingrese el pedido que desea completar");
                byte pedidoSeleccionado = scanner.nextByte();
                scanner.nextLine();
                System.out.print("Ingrese cualquier tecla para indicar que el pedido ha sido finalizado");

                byte marcarFinalizado = scanner.nextByte();
                scanner.nextLine();

                // Enviar los datos al servidor
                salida.println(pedidoSeleccionado);
                salida.println(marcarFinalizado);

            } else if (perfil == 4) {
                // Opcion de reporte 1
                System.out.println(
                        "Presione 1 para ver los productos vendidos y la ganancia total \nPresione 2 para ver los servicios express");
                Byte opcionOfthis = scanner.nextByte();
                salida.println(opcionOfthis);
                Scanner serverInput = new Scanner(clienteSocket.getInputStream());

                switch (opcionOfthis) {
                    // Opcion de reporte 2
                    case 1:

                        while (serverInput.hasNextLine()) {
                            String menuLine = serverInput.nextLine();
                            if (menuLine.isEmpty()) {
                                break; // Exit when an empty line is encountered
                            }
                            System.out.println(menuLine);
                        }
                    case 2:
                        while (serverInput.hasNextLine()) {
                            String menuLine = serverInput.nextLine();
                            if (menuLine.isEmpty()) {
                                break; // Exit when an empty line is encountered
                            }
                            System.out.println(menuLine);
                        }
                }

            } else {
                System.out.println("Perfil no válido");
            }
            clienteSocket.close();
            scanner.close();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}