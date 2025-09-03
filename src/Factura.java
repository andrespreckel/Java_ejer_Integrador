public class Factura {
        private int dni;
        private Cliente cliente;
        private Producto producto;
        private String fecha;
        private double total;


    public Factura() {
    }

    public Factura(int dni, Cliente cliente, Producto producto, String fecha, double total) {
        this.dni = dni;
        this.cliente = cliente;
        this.producto = producto;
        this.fecha = fecha;
        this.total = total;
    }

    public String mostrarInfo() {
        return "Factura{" +
                "dni=" + dni +
                ", cliente=" + cliente +
                ", producto=" + producto +
                ", fecha='" + fecha + '\'' +
                ", total=" + total +
                '}';
    }
}
