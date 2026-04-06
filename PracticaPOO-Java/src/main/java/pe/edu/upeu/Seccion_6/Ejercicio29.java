package pe.edu.upeu.Seccion_6;

interface Pago {
    void pagar(double monto);
}

class Tarjeta implements Pago {
    public void pagar(double monto){
        System.out.println("Pagado con tarjeta: "+monto);
    }
}

public class Ejercicio29 {
    public static void main(String[] args) {
        Pago p = new Tarjeta();
        p.pagar(100);
    }
}