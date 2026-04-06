package pe.edu.upeu.Seccion_2;

class Cuenta {
    private double saldo;

    public void depositar(double m){
        if(m>0) saldo+=m;
    }

    public void retirar(double m){
        if(m<=saldo) saldo-=m;
        else System.out.println("Saldo insuficiente");
    }

    public double getSaldo(){
        return saldo;
    }
}

public class Ejercicio6 {
    public static void main(String[] args) {
        Cuenta c = new Cuenta();
        c.depositar(100);
        c.retirar(30);
        System.out.println("Saldo: "+c.getSaldo());
    }
}