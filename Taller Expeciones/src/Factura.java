public class Factura {

    private String concepto;
    private double valor;
    private String nombre;

    public Factura(String concepto, double valor, String nombre) {
        this.concepto = concepto;
        this.valor = valor;
        this.nombre = nombre;
    }

    public double getValor() {
        return valor;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Concepto: " + concepto + " | Valor: $" + valor + " | Consumidor: " + nombre;
    }
}