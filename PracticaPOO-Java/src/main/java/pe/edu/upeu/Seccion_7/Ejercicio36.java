package pe.edu.upeu.Seccion_7;

enum Semaforo {
    ROJO {
        public Semaforo siguiente() { return VERDE; }
    },
    VERDE {
        public Semaforo siguiente() { return AMARILLO; }
    },
    AMARILLO {
        public Semaforo siguiente() { return ROJO; }
    };

    public abstract Semaforo siguiente();
}

public class Ejercicio36 {
    public static void main(String[] args) {
        Semaforo estado = Semaforo.ROJO;

        for (int i = 0; i < 6; i++) {
            System.out.println("Estado: " + estado);
            estado = estado.siguiente();
        }
    }
}
