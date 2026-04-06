package pe.edu.upeu.Seccion_5;

abstract class Envio {
    abstract double costo();
}

class Aereo extends Envio {
    double costo(){ return 150; }
}

public class Ejercicio24 {
    public static void main(String[] args) {
        Envio e = new Aereo();
        System.out.println(e.costo());
    }
}
