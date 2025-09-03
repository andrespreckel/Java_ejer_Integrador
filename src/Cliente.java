public class Cliente {
        private int dni;
        private String nombre;
        private String apellido;
        private String emial;

    public Cliente() {
    }

    public Cliente(int dni, String apellido, String nombre, String emial) {
        this.dni = dni;
        this.apellido = apellido;
        this.nombre = nombre;
        this.emial = emial;
    }

    public String mostarInfo() {
        return "Cliente{" +
                "dni=" + dni +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", emial='" + emial + '\'' +
                '}';
    }
}
