package pe.edu.upeu.Seccion_6;

import java.util.*;

class Empleado implements Comparable<Empleado>{
    String nombre;
    int edad;

    Empleado(String n,int e){
        nombre=n;edad=e;
    }

    public int compareTo(Empleado e){
        return this.edad - e.edad;
    }
}

public class Ejercicio30 {
    public static void main(String[] args) {
        ArrayList<Empleado> lista = new ArrayList<>();
        lista.add(new Empleado("Ana",25));
        lista.add(new Empleado("Luis",20));

        Collections.sort(lista);

        for(Empleado e:lista){
            System.out.println(e.nombre+" "+e.edad);
        }
    }
}
