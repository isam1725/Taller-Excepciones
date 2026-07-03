import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Club club = new Club();

    public static void main(String[] args) {

        int opcion = 0;

        do {
            try {
                mostrarMenu();
                opcion = leerEntero("Elija una opción: ");

                switch (opcion) {
                    case 1:
                        afiliarSocio();
                        break;
                    case 2:
                        registrarAutorizado();
                        break;
                    case 3:
                        registrarConsumo();
                        break;
                    case 4:
                        pagarFactura();
                        break;
                    case 5:
                        aumentarFondos();
                        break;
                    case 6:
                        consultarTotalConsumos();
                        break;
                    case 7:
                        verificarEliminarSocio();
                        break;
                    case 8:
                        System.out.println("Programa finalizado.");
                        break;
                    default:
                        throw new ClubException("Opción incorrecta. Intente otra vez.");
                }

            } catch (ClubException e) {
                System.out.println("Error controlado: " + e.getMessage());
            }

        } while (opcion != 8);
    }

    public static void mostrarMenu() {
        System.out.println("\nMENÚ CLUB SOCIALa ");
        System.out.println("1. Afiliar socio");
        System.out.println("2. Registrar persona autorizada");
        System.out.println("3. Registrar consumo");
        System.out.println("4. Pagar factura");
        System.out.println("5. Aumentar fondos");
        System.out.println("6. Consultar total de consumos");
        System.out.println("7. Verificar si se puede eliminar socio");
        System.out.println("8. Salir");
    }

    public static void afiliarSocio() throws ClubException {
        String cedula = leerCedula();
        String nombre = leerTexto("Ingrese el nombre del socio: ");
        Tipo tipo = leerTipo();

        club.afiliarSocio(cedula, nombre, tipo);
        System.out.println("Socio afiliado correctamente.");
    }

    public static void registrarAutorizado() throws ClubException {
        String cedula = leerCedula();
        String autorizado = leerTexto("Ingrese el nombre del autorizado: ");

        club.agregarAutorizado(cedula, autorizado);
        System.out.println("Autorizado registrado correctamente.");
    }

    public static void registrarConsumo() throws ClubException {
        String cedula = leerCedula();
        String consumidor = leerTexto("Ingrese el nombre de quien consume: ");
        String concepto = leerTexto("Ingrese el concepto: ");
        double valor = leerDouble("Ingrese el valor del consumo: ");

        club.registrarConsumo(cedula, consumidor, concepto, valor);
        System.out.println("Consumo registrado correctamente.");
    }

    public static void pagarFactura() throws ClubException {
        String cedula = leerCedula();

        System.out.println("Facturas pendientes:");
        club.mostrarFacturas(cedula);

        int numeroFactura = leerEntero("Ingrese el número de factura a pagar: ");

        club.pagarFactura(cedula, numeroFactura);
        System.out.println("Factura pagada correctamente.");
    }

    public static void aumentarFondos() throws ClubException {
        String cedula = leerCedula();
        double valor = leerDouble("Ingrese el valor a aumentar: ");

        club.aumentarFondos(cedula, valor);
        System.out.println("Fondos aumentados correctamente.");
    }

    public static void consultarTotalConsumos() throws ClubException {
        String cedula = leerCedula();

        double total = club.totalConsumosSocio(cedula);
        System.out.println("Total de consumos pendientes: $" + total);
    }

    public static void verificarEliminarSocio() throws ClubException {
        String cedula = leerCedula();

        if (club.sePuedeEliminarSocio(cedula)) {
            System.out.println("Sí se puede eliminar el socio.");
        }
    }

    public static String leerCedula() throws ClubException {
        System.out.print("Ingrese la cédula: ");
        String cedula = sc.nextLine();

        if (cedula.length() != 10) {
            throw new ClubException("La cédula debe tener 10 dígitos.");
        }

        for (int i = 0; i < cedula.length(); i++) {
            if (!Character.isDigit(cedula.charAt(i))) {
                throw new ClubException("La cédula solo debe tener números.");
            }
        }

        return cedula;
    }

    public static String leerTexto(String mensaje) throws ClubException {
        System.out.print(mensaje);
        String texto = sc.nextLine();

        if (texto.trim().isEmpty()) {
            throw new ClubException("El dato no puede estar vacío.");
        }

        return texto;
    }

    public static int leerEntero(String mensaje) throws ClubException {
        try {
            System.out.print(mensaje);
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            throw new ClubException("Debe ingresar un número entero válido.");
        }
    }

    public static double leerDouble(String mensaje) throws ClubException {
        try {
            System.out.print(mensaje);
            double valor = Double.parseDouble(sc.nextLine());

            if (valor <= 0) {
                throw new ClubException("El valor debe ser mayor a cero.");
            }

            return valor;
        } catch (NumberFormatException e) {
            throw new ClubException("Debe ingresar un valor numérico válido.");
        }
    }

    public static Tipo leerTipo() throws ClubException {
        System.out.println("Tipo de socio:");
        System.out.println("1. VIP");
        System.out.println("2. REGULAR");

        int opcion = leerEntero("Ingrese el tipo: ");

        if (opcion == 1) {
            return Tipo.VIP;
        } else if (opcion == 2) {
            return Tipo.REGULAR;
        } else {
            throw new ClubException("Tipo de socio incorrecto.");
        }
    }
}