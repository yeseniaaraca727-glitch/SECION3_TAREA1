package pe.edu.upeu.Sección_1;

import java.util.*;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    Producto(String n, double p, int c){
        nombre=n;precio=p;cantidad=c;
    }
}

public class Ejercicio3 {
    private ArrayList<Producto> carrito = new ArrayList<>();

    public void agregar(Producto p){
        carrito.add(p);
    }

    public double total(){
        double t=0;
        for(Producto p:carrito){
            t += p.precio * p.cantidad;
        }
        return t;
    }

    public void mostrar(){
        for(Producto p:carrito){
            System.out.println(p.nombre + " x" + p.cantidad);
        }
        System.out.println("Total: " + total());
    }

    public static void main(String[] args) {
        Ejercicio3 c = new Ejercicio3();
        c.agregar(new Producto("Laptop",2500,1));
        c.agregar(new Producto("Mouse",50,2));
        c.mostrar();
    }
}
