public class Pads extends  ProductoNoElectronico{
        private String tamaño;


    public Pads() {
    }

    public Pads(int id, String nombre, double precio, int stock, String tamaño) {
        super(id, nombre, precio, stock);
        this.tamaño = tamaño;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    @Override
    public String toString() {
        return "Pads{" +
                "tamaño='" + tamaño + '\'' +
                ", id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}
