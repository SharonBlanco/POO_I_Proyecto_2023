# Sistema de Gestión de Restaurante

## Descripción general

Este proyecto es un sistema que simula la operación interna de un restaurante. Permite gestionar clientes, empleados, repartidores, pedidos y un menú de productos. La comunicación entre los usuarios y el sistema se realiza mediante una arquitectura cliente-servidor utilizando Sockets en Java.

En términos sencillos, es una aplicación donde un cliente puede pedir comida (para comer en el local, para llevar o a domicilio), un empleado puede preparar esos pedidos, y un repartidor puede entregarlos.

---

## Funcionalidades por tipo de usuario

### Cliente

- Registrarse con datos personales (nombre, cédula, teléfono, dirección, edad, género).
- Consultar el menú del restaurante.
- Realizar pedidos en tres modalidades:
  - Consumo local: el cliente come en el restaurante, en una mesa específica.
  - Para llevar: el cliente recoge su pedido en el establecimiento.
  - Express (delivery): el pedido se envía a la dirección del cliente.
- Consultar el estado de su pedido (registrado, en preparación, listo o entregado).

### Empleado

- Registrarse con sus datos y tipo de puesto.
- Ver la lista de pedidos pendientes.
- Tomar un pedido y pasarlo al estado de preparación.
- Marcar un pedido como finalizado.

### Servicio Express (repartidor)

- Registrarse con datos personales y de su vehículo (placa, tipo, detalles).
- Recibir pedidos express listos para entrega.
- Registrar entregas realizadas, con un conteo acumulado.

---

## Arquitectura del sistema

El sistema se divide en tres paquetes principales:

### Paquete Personas

Contiene las clases relacionadas con los usuarios del sistema.

| Clase | Descripción |
|---|---|
| Persona | Clase base con nombre, cédula y teléfono. |
| Cliente | Extiende Persona. Incluye edad, género, direcciones y pedidos. |
| Empleado | Extiende Persona. Incluye tipo de puesto y restaurante asociado. |
| ServicioExpress | Extiende Persona. Representa un repartidor con vehículo asignado. |
| Dirección | Provincia, cantón, distrito y detalles adicionales. |
| MedioTransporte | Vehículo del repartidor con placa, tipo y detalles. |

### Paquete Pedidos

Contiene las clases que representan los distintos tipos de órdenes.

| Clase | Descripción |
|---|---|
| Pedido | Clase base con productos, costo, fecha, hora, estado y tiempos de preparación. |
| ConsumoLocal | Extiende Pedido. Agrega número de mesa. |
| Express | Extiende Pedido. Agrega dirección de entrega. |
| ParaLlevar | Extiende Pedido. Agrega fecha y hora de recogida. |

### Paquete Restaurante

Contiene la lógica central del negocio.

| Clase | Descripción |
|---|---|
| Restaurante | Gestiona clientes, empleados, pedidos, servicios express y ventas totales. |
| Menú | Administra la lista de productos. Permite agregar, buscar, eliminar y ordenar por ventas. |
| Producto | Representa un platillo o bebida con nombre, categoría, precio, tiempo estimado y descuento. |

---

## Comunicación cliente-servidor

El sistema utiliza Sockets TCP para la comunicación entre dos programas independientes:

- Servidor (Servidor.java): se ejecuta de forma continua escuchando conexiones en el puerto 12345. Recibe datos del usuario, procesa la lógica del restaurante y devuelve respuestas.
- Cliente (ClienteSockets.java): es la interfaz del usuario. Se conecta al servidor, presenta menús en consola y transmite las selecciones del usuario.

El flujo es el siguiente: el programa cliente envía información al servidor, el servidor la procesa y responde con el resultado correspondiente.

---

## Tecnologías utilizadas

- Lenguaje: Java
- Comunicación en red: Sockets TCP (java.net)
- Interfaz de usuario: consola de texto
- Documentación: Javadoc generado en HTML y diagrama de clases en PDF

---

## Instrucciones de ejecución

1. Compilar todos los archivos Java del proyecto.
2. Ejecutar el servidor en una terminal: `java SocketServidor.Servidor`
3. Ejecutar el cliente en una terminal separada: `java SocketCliente.ClienteSockets`
4. Seguir las instrucciones en pantalla para seleccionar el perfil (cliente, empleado o servicio express) y realizar las acciones disponibles.

---

## Estructura de archivos

```
Persona.java              Clase base de personas
Cliente.java              Clientes del restaurante
Empleado.java             Empleados del restaurante
ServicioExpress.java      Repartidores
Direccion.java            Direcciones de clientes
MedioTransporte.java      Vehículos de repartidores
Pedido.java               Pedido general
ConsumoLocal.java         Pedido para comer en mesa
Express.java              Pedido a domicilio
ParaLlevar.java           Pedido para recoger
Restaurante.java          Lógica principal del negocio
Menu.java                 Carta del restaurante
Producto.java             Platillos y bebidas
Servidor.java             Servidor del sistema
ClienteSockets.java       Cliente del sistema (interfaz de usuario)
main.java                 Punto de entrada alternativo
DiagramaDeClases.pdf      Diagrama visual de la estructura
documentacion/            Documentación Javadoc en HTML
```

---

## Datos precargados

El servidor inicia con un restaurante llamado "El Restaurante" y un menú que incluye los siguientes productos: Hamburguesa (1500 colones), Taco (1200 colones), Burrito (2200 colones), Ensalada (2200 colones) y Fresco Natural (1000 colones).
