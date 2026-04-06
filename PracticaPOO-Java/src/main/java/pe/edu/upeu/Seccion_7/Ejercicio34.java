package pe.edu.upeu.Seccion_7;

enum Operacion {
    SUMA {
        public double aplicar(double a, double b) {
            return a + b;
        }
    },
    RESTA {
        public double aplicar(double a, double b) {
            return a - b;
        }
    },
    MULTIPLICACION {
        public double aplicar(double a, double b) {
            return a * b;
        }
    },
    DIVISION {
        public double aplicar(double a, double b) {
            if (b == 0) {
                System.out.println("Error: división por cero");
                return 0;
            }
            return a / b;
        }
    };

    public abstract double aplicar(double a, double b);
}

public class Ejercicio34 {
    public static void main(String[] args) {
        double a = 10, b = 5;

        for (Operacion op : Operacion.values()) {
            System.out.println(op + ": " + op.aplicar(a, b));
        }
    }
}