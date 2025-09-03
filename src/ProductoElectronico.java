public class ProductoElectronico extends Producto{
    protected String marca;

    public ProductoElectronico() {
    }

    public ProductoElectronico(int id, String nombre, double precio, int stock, String marca) {
        super(id, nombre, precio, stock);
        this.marca = marca;
    }

    @Override
    public String toString() {
        return super.toString() +
                "ProductoElectronico{" +
                "marca='" + marca + '\'' +
                '}';
    }
}
