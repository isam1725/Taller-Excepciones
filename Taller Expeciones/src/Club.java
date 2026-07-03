import java.util.ArrayList;

public class Club {

    private ArrayList<Socio> socios;

    public Club() {
        socios = new ArrayList<>();
    }

    public Socio buscarSocio(String cedula) {
        for (Socio socio : socios) {
            if (socio.getCedula().equals(cedula)) {
                return socio;
            }
        }
        return null;
    }

    public int contarVip() {
        int contador = 0;

        for (Socio socio : socios) {
            if (socio.getTipo() == Tipo.VIP) {
                contador++;
            }
        }

        return contador;
    }

    public void afiliarSocio(String cedula, String nombre, Tipo tipo) throws ClubException {
        if (buscarSocio(cedula) != null) {
            throw new ClubException("Ya existe un socio con esa cédula.");
        }

        if (tipo == Tipo.VIP && contarVip() >= 3) {
            throw new ClubException("No se pueden registrar más de 3 socios VIP.");
        }

        socios.add(new Socio(cedula, nombre, tipo));
    }

    public void agregarAutorizado(String cedula, String nombreAutorizado) throws ClubException {
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            throw new ClubException("No existe un socio con esa cédula.");
        }

        socio.agregarAutorizado(nombreAutorizado);
    }

    public void registrarConsumo(String cedula, String nombreConsumidor, String concepto, double valor) throws ClubException {
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            throw new ClubException("No existe un socio con esa cédula.");
        }

        socio.registrarConsumo(nombreConsumidor, concepto, valor);
    }

    public void pagarFactura(String cedula, int numeroFactura) throws ClubException {
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            throw new ClubException("No existe un socio con esa cédula.");
        }

        socio.pagarFactura(numeroFactura);
    }

    public void aumentarFondos(String cedula, double valor) throws ClubException {
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            throw new ClubException("No existe un socio con esa cédula.");
        }

        socio.aumentarFondos(valor);
    }

    public double totalConsumosSocio(String cedula) throws ClubException {
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            throw new ClubException("No existe un socio con esa cédula.");
        }

        return socio.totalConsumos();
    }

    public boolean sePuedeEliminarSocio(String cedula) throws ClubException {
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            throw new ClubException("No existe un socio con esa cédula.");
        }

        if (socio.getTipo() == Tipo.VIP) {
            throw new ClubException("No se puede eliminar un socio VIP.");
        }

        if (!socio.getFacturas().isEmpty()) {
            throw new ClubException("No se puede eliminar porque tiene facturas pendientes.");
        }

        if (socio.getAutorizados().size() > 1) {
            throw new ClubException("No se puede eliminar porque tiene más de un autorizado.");
        }

        return true;
    }

    public void mostrarFacturas(String cedula) throws ClubException {
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            throw new ClubException("No existe un socio con esa cédula.");
        }

        if (socio.getFacturas().isEmpty()) {
            throw new ClubException("El socio no tiene facturas pendientes.");
        }

        for (int i = 0; i < socio.getFacturas().size(); i++) {
            System.out.println((i + 1) + ". " + socio.getFacturas().get(i));
        }
    }
}