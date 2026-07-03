import java.util.ArrayList;

public class Socio {

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipo;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio(String cedula, String nombre, Tipo tipo) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.tipo = tipo;
        this.facturas = new ArrayList<>();
        this.autorizados = new ArrayList<>();

        if (tipo == Tipo.VIP) {
            this.fondos = 100;
        } else {
            this.fondos = 50;
        }
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public double getFondos() {
        return fondos;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public ArrayList<Factura> getFacturas() {
        return facturas;
    }

    public ArrayList<String> getAutorizados() {
        return autorizados;
    }

    public void aumentarFondos(double valor) throws ClubException {
        if (valor <= 0) {
            throw new ClubException("El valor debe ser mayor a cero.");
        }

        double maximo = tipo == Tipo.VIP ? 5000 : 1000;

        if (fondos + valor > maximo) {
            throw new ClubException("El socio supera el monto máximo permitido.");
        }

        fondos += valor;
    }

    public void agregarAutorizado(String nombreAutorizado) throws ClubException {
        if (nombreAutorizado.trim().isEmpty()) {
            throw new ClubException("El nombre del autorizado no puede estar vacío.");
        }

        if (autorizados.contains(nombreAutorizado)) {
            throw new ClubException("Ese autorizado ya está registrado.");
        }

        if (fondos <= 0) {
            throw new ClubException("El socio no tiene fondos disponibles.");
        }

        autorizados.add(nombreAutorizado);
    }

    public void registrarConsumo(String nombreConsumidor, String concepto, double valor) throws ClubException {
        if (concepto.trim().isEmpty()) {
            throw new ClubException("El concepto no puede estar vacío.");
        }

        if (valor <= 0) {
            throw new ClubException("El valor del consumo debe ser mayor a cero.");
        }

        if (valor > fondos) {
            throw new ClubException("No hay fondos suficientes para registrar el consumo.");
        }

        boolean esSocio = nombreConsumidor.equalsIgnoreCase(nombre);
        boolean esAutorizado = autorizados.contains(nombreConsumidor);

        if (!esSocio && !esAutorizado) {
            throw new ClubException("La persona no está autorizada para consumir.");
        }

        facturas.add(new Factura(concepto, valor, nombreConsumidor));
    }

    public void pagarFactura(int numeroFactura) throws ClubException {
        if (numeroFactura < 1 || numeroFactura > facturas.size()) {
            throw new ClubException("Número de factura incorrecto.");
        }

        Factura factura = facturas.get(numeroFactura - 1);

        if (factura.getValor() > fondos) {
            throw new ClubException("No hay fondos suficientes para pagar la factura.");
        }

        fondos -= factura.getValor();
        facturas.remove(numeroFactura - 1);
    }

    public double totalConsumos() {
        double total = 0;

        for (Factura factura : facturas) {
            total += factura.getValor();
        }

        return total;
    }
}
