public class Pantalla extends ProductoElectronico{
    private String resolución;

    public Pantalla() {
    }

    public Pantalla(int id, String nombre, double precio, int stock, String marca, String resolución) {
        super(id, nombre, precio, stock, marca);
        this.resolución = resolución;
    }

    public String getResolución() {
        return resolución;
    }

    public void setResolución(String resolución) {
        this.resolución = resolución;
    }

    @Override
    public String toString() {
        return "Pantalla{" +
                "resolución='" + resolución + '\'' +
                ", marca='" + marca + '\'' +
                ", id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}
