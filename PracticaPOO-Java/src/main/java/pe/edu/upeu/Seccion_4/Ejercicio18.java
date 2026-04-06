package pe.edu.upeu.Seccion_4;

class Notificacion {
    public void enviar(){
        System.out.println("Base");
    }
}

class Email extends Notificacion {
    public void enviar(){
        System.out.println("Email enviado");
    }
}

class SMS extends Notificacion {
    public void enviar(){
        System.out.println("SMS enviado");
    }
}

public class Ejercicio18 {
    public static void main(String[] args) {
        Notificacion n1 = new Email();
        Notificacion n2 = new SMS();

        n1.enviar();
        n2.enviar();
    }
}
