package SocketServidor;

import java.util.Scanner;
import SocketServidor.main;
import RestaurantePaquete.Restaurante;
import Personas.Cliente;
import Personas.Empleado;
import Personas.ServicioExpress;
import Personas.Direccion;

/**
 * Clase principal (main) que contiene Metodos para interactuar con el usuario y
 * recopilar informacion.
 */
public class main {

  /**
   * Metodo para solicitar una Direccion al usuario.
   *
   * @return Un objeto de tipo Direccion con la informacion ingresada por el
   *         usuario.
   */
  public static Direccion solicitudDireccion()
  // Codigo para solicitar y recopilar informacion de Direccion.
  {
    Scanner scanner = new Scanner(System.in);
    moveTo(1, 13);
    String provincia = scanner.nextLine();
    moveTo(2, 13);
    String canton = scanner.nextLine();
    moveTo(3, 15);
    String distrito = scanner.nextLine();
    moveTo(4, 23);
    String direccionDetalles = scanner.nextLine();
    return (new Direccion(provincia, canton, distrito, direccionDetalles));
  }

  /**
   * Metodo para solicitar informacion de un cliente al usuario.
   *
   * @return Un objeto de tipo Cliente con la informacion ingresada por el
   *         usuario.
   */
  public static Cliente solicitudCliente()
  // Codigo para solicitar y recopilar informacion de cliente.
  {
    moveTo(3, 13);
    Scanner scanner = new Scanner(System.in);
    int cedula = scanner.nextInt();
    scanner.nextLine();
    moveTo(4, 13);
    String nombre = scanner.nextLine();
    moveTo(5, 15);
    int telefonos = scanner.nextInt();
    scanner.nextLine();
    moveTo(6, 13);
    String genero = scanner.nextLine();
    moveTo(7, 11);
    byte edad = scanner.nextByte();
    scanner.nextLine();
    moveTo(8, 16);
    String provincia = scanner.nextLine();
    moveTo(9, 13);
    String canton = scanner.nextLine();
    moveTo(10, 15);
    String distrito = scanner.nextLine();
    moveTo(11, 23);
    String direccionDetalles = scanner.nextLine();

    return (new Cliente(nombre, cedula, telefonos, genero, edad, provincia, canton, distrito, direccionDetalles));

  }

  /**
   * Metodo para solicitar informacion de un empleado al usuario.
   *
   * @param restaurante El restaurante al que está asociado el empleado.
   * @return Un objeto de tipo Empleado con la informacion ingresada por el
   *         usuario.
   */
  public static Empleado solicitudEmpleado(Restaurante restaurante)
  // Codigo para solicitar y recopilar informacion de empleado.
  {
    moveTo(3, 13);
    Scanner scanner = new Scanner(System.in);
    int cedula = scanner.nextInt();
    scanner.nextLine();
    moveTo(4, 13);
    String nombre = scanner.nextLine();
    moveTo(5, 15);
    int telefonos = scanner.nextInt();
    scanner.nextLine();
    moveTo(6, 11);
    String tipo = scanner.nextLine();

    return (new Empleado(nombre, cedula, telefonos, tipo, restaurante));

  }

  /**
   * Metodo para solicitar informacion de un servicio express al usuario.
   *
   * @return Un objeto de tipo ServicioExpress con la informacion ingresada por el
   *         usuario.
   */
  public static ServicioExpress solicitudServicioExpress()
  // Codigo para solicitar y recopilar informacion de servicio express.
  {
    moveTo(3, 13);
    Scanner scanner = new Scanner(System.in);
    int cedula = scanner.nextInt();
    scanner.nextLine();
    moveTo(4, 13);
    String nombre = scanner.nextLine();
    moveTo(5, 15);
    int telefonos = scanner.nextInt();
    scanner.nextLine();
    moveTo(6, 11);
    String placa = scanner.nextLine();
    moveTo(7, 12);
    String tipo = scanner.nextLine();
    moveTo(8, 15);
    String detalles = scanner.nextLine();

    return (new ServicioExpress(nombre, cedula, telefonos, placa, tipo, detalles));

  }

  /**
   * Metodo para mostrar un formulario de Direccion en la consola.
   */
  public static void formularioDireccion()
  // Codigo para mostrar un formulario de Direccion en la consola.
  {
    String codigoLimpiar = "\u001b[H\u001b[2J";
    System.out.println(codigoLimpiar);

    printTo(1, 5, "Provincia:");
    printTo(2, 5, "Canton:");
    printTo(3, 5, "Distrito:");
    printTo(4, 5, "Direccion exacta:");
  }

  /**
   * Metodo para mostrar un formulario de cliente en la consola.
   */
  public static void formularioCliente()
  // Codigo para mostrar un formulario de cliente en la consola.
  {
    String codigoLimpiar = "\u001b[H\u001b[2J";
    System.out.println(codigoLimpiar);

    printTo(1, 5, "Registro de Clientes:");
    printTo(3, 5, "Cedula:");
    printTo(4, 5, "Nombre:");
    printTo(5, 5, "Telefono:");
    printTo(6, 5, "Genero:");
    printTo(7, 5, "Edad:");
    printTo(8, 5, "Provincia:");
    printTo(9, 5, "Canton:");
    printTo(10, 5, "Distrito:");
    printTo(11, 5, "Direccion exacta:");
  }

  /**
   * Metodo para mostrar un formulario de empleado en la consola.
   */
  public static void formularioEmpleado()
  // Codigo para mostrar un formulario de empleado en la consola.
  {
    String codigoLimpiar = "\u001b[H\u001b[2J";
    System.out.println(codigoLimpiar);

    printTo(1, 5, "Registro de Empleados:");
    printTo(3, 5, "Cedula:");
    printTo(4, 5, "Nombre:");
    printTo(5, 5, "Telefono:");
    printTo(6, 5, "Tipo:");
  }

  /**
   * Metodo para mostrar un formulario de servicio express en la consola.
   */
  public static void formularioServicioExpress()
  // Codigo para mostrar un formulario de servicio express en la consola.
  {
    String codigoLimpiar = "\u001b[H\u001b[2J";
    System.out.println(codigoLimpiar);

    printTo(1, 5, "Registro de Servidores Express:");
    printTo(3, 5, "Cedula:");
    printTo(4, 5, "Nombre:");
    printTo(5, 5, "Telefono:");
    printTo(6, 5, "Tipo:");
    printTo(7, 5, "Placa:");
    printTo(8, 5, "Detalles:");
  }

  /**
   * Metodo para mover el cursor de la consola a una posicion especifica.
   *
   * @param linea   La línea a la que se moverá el cursor.
   * @param columna La columna a la que se moverá el cursor.
   */
  public static void moveTo(int linea, int columna) {
    System.out.print("\u001b[" + linea + ";" + columna + "H");
  }

  /**
   * Metodo para imprimir texto en una posicion especifica de la consola.
   *
   * @param linea   La línea en la que se imprimira el texto.
   * @param columna La columna en la que se imprimira el texto.
   * @param texto   El texto que se imprimira en la consola.
   */
  public static void printTo(int linea, int columna, String texto) {
    System.out.print("\u001b[" + linea + ";" + columna + "H");
    System.out.print(texto);

  }

}