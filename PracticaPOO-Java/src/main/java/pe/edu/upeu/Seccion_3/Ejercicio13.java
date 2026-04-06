package pe.edu.upeu.Seccion_3;

class Empleado {
    double salario;
    public double calcular(){ return salario; }
}

class Gerente extends Empleado {
    double bono;
    public double calcular(){
        return salario + bono;
    }
}

public class Ejercicio13 {
    public static void main(String[] args) {
        Gerente g = new Gerente();
        g.salario=1000;
        g.bono=300;
        System.out.println(g.calcular());
    }
}
