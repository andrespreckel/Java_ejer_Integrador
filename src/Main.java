public class Main {
    public static void main(String[] args) {
        // Un solo gestor para Personas
        Gestor<Producto> gestor = new Gestor<>();

        gestor.agregar(new Mouse(12, "Mouse inalam", 5000, 7, "Logitech", "Inalambrico con luz"));
        gestor.agregar(new Silla(11, "Silla Gamer", 150000, 5, "Cuero sintetico"));


        gestor.listar();

    }
}