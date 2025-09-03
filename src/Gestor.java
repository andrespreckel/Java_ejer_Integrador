import java.util.ArrayList;

class Gestor<T extends Producto> {
    private ArrayList<T> lista = new ArrayList<>();

    public void agregar(T obj) {
        lista.add(obj);
    }

    /**public void listar() {
        for (T obj : lista) {
            obj.mostarInfo(); // Método común a todas las personas
        }
    }**/

    public ArrayList<T> getLista() {
        return lista;
    }

    public void listar() {
        for (T obj : lista) {
            System.out.println(obj); // Llama automáticamente a toString()
        }
    }

}