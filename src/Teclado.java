public class Teclado extends ProductoElectronico{
        private String tipo;

    public Teclado() {
    }

    public Teclado(int id, String nombre, double precio, int stock, String marca, String tipo) {
        super(id, nombre, precio, stock, marca);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Teclado{" +
                "tipo='" + tipo + '\'' +
                ", marca='" + marca + '\'' +
                ", id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}
