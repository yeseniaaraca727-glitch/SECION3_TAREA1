package pe.edu.upeu.Seccion_8;

import java.util.*;

class Lista {
    private ArrayList<Integer> datos = new ArrayList<>();

    public void agregar(int n) {
        datos.add(n);
    }

    class Iterador {
        private int indice = 0;

        public boolean hasNext() {
            return indice < datos.size();
        }

        public int next() {
            return datos.get(indice++);
        }
    }

    public Iterador obtenerIterador() {
        return new Iterador();
    }
}

public class Ejercicio38 {
    public static void main(String[] args) {
        Lista lista = new Lista();
        lista.agregar(10);
        lista.agregar(20);
        lista.agregar(30);

        Lista.Iterador it = lista.obtenerIterador();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}