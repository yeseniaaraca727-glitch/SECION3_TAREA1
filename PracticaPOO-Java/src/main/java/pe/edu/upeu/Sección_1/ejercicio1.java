package pe.edu.upeu.Sección_1;

import java.util.*;

class Ejercicio1 {
    private ArrayList<String> lista = new ArrayList<>();

    public void agregar(String p) {
        if (!lista.contains(p)) {
            lista.add(p);
        } else {
            System.out.println("Producto duplicado");
        }
    }

    public void eliminar(String p) {
        lista.remove(p);
    }

    public void mostrar() {
        Collections.sort(lista);
        System.out.println(lista);
    }

    public static void main(String[] args) {
        Ejercicio1 l = new Ejercicio1();
        l.agregar("Leche");
        l.agregar("Pan");
        l.agregar("Leche");
        l.mostrar();
    }
}
