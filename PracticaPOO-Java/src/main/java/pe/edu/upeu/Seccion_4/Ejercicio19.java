package pe.edu.upeu.Seccion_4;


class Impuesto {
    public double calcular(double m){ return 0; }
}

class Peru extends Impuesto {
    public double calcular(double m){ return m*0.18; }
}

class USA extends Impuesto {
    public double calcular(double m){ return m*0.10; }
}

public class Ejercicio19 {
    public static void main(String[] args) {
        Impuesto i1 = new Peru();
        Impuesto i2 = new USA();

        System.out.println(i1.calcular(100));
        System.out.println(i2.calcular(100));
    }
}