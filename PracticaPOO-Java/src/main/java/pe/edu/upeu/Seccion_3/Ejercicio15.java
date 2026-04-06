package pe.edu.upeu.Seccion_3;

import java.util.*;

class Figura {
    public double area(){ return 0; }
}

class Circulo extends Figura {
    double r;
    Circulo(double r){this.r=r;}
    public double area(){ return Math.PI*r*r; }
}

class Rectangulo extends Figura {
    double b,h;
    Rectangulo(double b,double h){this.b=b;this.h=h;}
    public double area(){ return b*h; }
}

public class Ejercicio15 {
    public static void main(String[] args) {
        ArrayList<Figura> lista = new ArrayList<>();
        lista.add(new Circulo(2));
        lista.add(new Rectangulo(3,4));

        for(Figura f:lista){
            System.out.println(f.area());
        }
    }
}
