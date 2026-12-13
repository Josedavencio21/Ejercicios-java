import java.util.Scanner;

public class SistemaReservas {

    static Scanner teclado = new Scanner(System.in);

    // Configuración inicial del avión
    static int asientosDisponibles = 30;
    static int reservasRealizadas = 0;

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    reservarVuelo();
                    break;

                case 2:
                    consultarAsientos();
                    break;

                case 3:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;

                default:
                    System.out.println("Opción incorrecta. Intente nuevamente.");
            }

        } while (opcion != 3);
    }

    // Función para mostrar el menú principal
    public static void mostrarMenu() {

        System.out.println("\n=================================");
        System.out.println("     SISTEMA DE RESERVAS");
        System.out.println("=================================");
        System.out.println("1. Reservar vuelo");
        System.out.println("2. Consultar asientos disponibles");
        System.out.println("3. Salir");
        System.out.println("=================================");
    }

    // Función principal para reservar vuelos
    public static void reservarVuelo() {

        if (asientosDisponibles <= 0) {
            System.out.println("No existen asientos disponibles.");
            return;
        }

        System.out.println("\n--- DATOS DEL PASAJERO ---");

        String nombre;

        do {
            System.out.print("Ingrese su nombre completo: ");
            nombre = teclado.nextLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
            }

        } while (nombre.isEmpty());

        String documento;

        do {
            System.out.print("Ingrese su cédula o pasaporte: ");
            documento = teclado.nextLine().trim();

            if (documento.isEmpty()) {
                System.out.println("El documento no puede estar vacío.");
            }

        } while (documento.isEmpty());

        int edad;

        do {
            edad = leerEntero("Ingrese su edad: ");

            if (edad <= 0 || edad > 120) {
                System.out.println("Ingrese una edad válida.");
            }

        } while (edad <= 0 || edad > 120);

        // Validar tiempo de reserva
        System.out.println("\n--- DISPONIBILIDAD DEL VUELO ---");

        int horasAntes = leerEntero(
            "¿Cuántas horas faltan para la salida del vuelo?: "
        );

        if (horasAntes < 24) {
            System.out.println(
                "No se permiten reservas con menos de 24 horas de anticipación."
            );
            return;
        }

        // Seleccionar tipo de boleto
        System.out.println("\n--- TIPOS DE BOLETOS ---");
        System.out.println("1. Económico - Guayaquil a Quito");
        System.out.println("2. Ejecutivo - Guayaquil a Cuenca");
        System.out.println("3. Internacional - Guayaquil a Bogotá");

        int tipoBoleto = leerEntero("Seleccione el boleto: ");

        String ruta;
        int cantidadMaximaMaletas;
        double pesoMaximo;

        switch (tipoBoleto) {

            case 1:
                ruta = "Guayaquil - Quito";
                cantidadMaximaMaletas = 1;
                pesoMaximo = 23;
                break;

            case 2:
                ruta = "Guayaquil - Cuenca";
                cantidadMaximaMaletas = 2;
                pesoMaximo = 23;
                break;

            case 3:
                ruta = "Guayaquil - Bogotá";
                cantidadMaximaMaletas = 2;
                pesoMaximo = 25;
                break;

            default:
                System.out.println("Tipo de boleto no válido.");
                return;
        }

        // Validación del equipaje
        System.out.println("\n--- REGISTRO DE EQUIPAJE ---");

        System.out.println(
            "Cantidad máxima de maletas: " + cantidadMaximaMaletas
        );

        System.out.println(
            "Peso máximo por maleta: " + pesoMaximo + " kg"
        );

        int cantidadMaletas = leerEntero(
            "Ingrese la cantidad de maletas: "
        );

        if (cantidadMaletas < 0 ||
            cantidadMaletas > cantidadMaximaMaletas) {

            System.out.println(
                "La cantidad de maletas no está permitida."
            );
            return;
        }

        double pesoTotal = 0;

        for (int i = 1; i <= cantidadMaletas; i++) {

            double peso = leerDecimal(
                "Ingrese el peso de la maleta " + i + " en kg: "
            );

            if (peso <= 0 || peso > pesoMaximo) {

                System.out.println(
                    "El peso de la maleta no está permitido."
                );
                return;
            }

            pesoTotal += peso;
        }

        // Confirmación de la reserva
        asientosDisponibles--;
        reservasRealizadas++;

        System.out.println("\n=================================");
        System.out.println("       RESERVA CONFIRMADA");
        System.out.println("=================================");
        System.out.println("Código: RES-" + reservasRealizadas);
        System.out.println("Pasajero: " + nombre);
        System.out.println("Documento: " + documento);
        System.out.println("Edad: " + edad);
        System.out.println("Ruta: " + ruta);
        System.out.println("Maletas: " + cantidadMaletas);
        System.out.println("Peso total: " + pesoTotal + " kg");
        System.out.println("Asientos restantes: " + asientosDisponibles);
        System.out.println("=================================");
    }

    // Función para consultar asientos
    public static void consultarAsientos() {

        System.out.println("\n--- CONSULTA DE ASIENTOS ---");

        System.out.println(
            "Asientos disponibles: " + asientosDisponibles
        );

        System.out.println(
            "Reservas realizadas: " + reservasRealizadas
        );
    }

    // Función para leer números enteros
    public static int leerEntero(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {
                return Integer.parseInt(
                    teclado.nextLine().trim()
                );

            } catch (NumberFormatException error) {

                System.out.println(
                    "Error: debe ingresar un número entero."
                );
            }
        }
    }

    // Función para leer números decimales
    public static double leerDecimal(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {
                String entrada = teclado.nextLine()
                                        .trim()
                                        .replace(",", ".");

                double numero = Double.parseDouble(entrada);

                if (!Double.isFinite(numero)) {
                    throw new NumberFormatException();
                }

                return numero;

            } catch (NumberFormatException error) {

                System.out.println(
                    "Error: ingrese un peso numérico válido."
                );
            }
        }
    }
}