package pe.edu.upeu.Seccion_8;

class Usuario {
    private String nombre;
    private int edad;

    private Usuario() {}

    public void mostrar() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }

    public static class Builder {
        private Usuario u = new Usuario();

        public Builder setNombre(String n) {
            u.nombre = n;
            return this;
        }

        public Builder setEdad(int e) {
            u.edad = e;
            return this;
        }

        public Usuario build() {
            return u;
        }
    }
}

public class Ejercicio39 {
    public static void main(String[] args) {
        Usuario u = new Usuario.Builder()
                .setNombre("Juan")
                .setEdad(20)
                .build();

        u.mostrar();
    }
}