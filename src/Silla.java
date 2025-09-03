public class Silla extends ProductoNoElectronico {
        private String material;

    public Silla() {
    }

    public Silla(int id, String nombre, double precio, int stock, String material) {
        super(id, nombre, precio, stock);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

   // @Override
    public String mostrarInfo() {
        return "Silla{" +
                "material='" + material + '\'' +
                ", id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}
