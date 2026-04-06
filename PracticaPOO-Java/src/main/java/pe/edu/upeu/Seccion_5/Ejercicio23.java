package pe.edu.upeu.Seccion_5;


abstract class Figura {
    abstract double area();
}

class Cuadrado extends Figura {
    double l;
    Cuadrado(double l){this.l=l;}
    double area(){ return l*l; }
}

public class Ejercicio23 {
    public static void main(String[] args) {
        Figura f = new Cuadrado(5);
        System.out.println(f.area());
    }
}