package pe.edu.upeu.Seccion_2;

import java.util.*;

class Producto {
    String nombre;
    double precio;
    int stock;

    Producto(String n,double p,int s){
        nombre=n;precio=p;stock=s;
    }
}

public class Ejercicio8 {
    private ArrayList<Producto> lista = new ArrayList<>();
    private double dinero=0;

    public void agregarProducto(Producto p){
        lista.add(p);
    }

    public void insertar(double m){
        dinero += m;
    }

    public void comprar(int i){
        Producto p = lista.get(i);
        if(p.stock>0 && dinero>=p.precio){
            p.stock--;
            dinero -= p.precio;
            System.out.println("Compraste "+p.nombre);
        }else{
            System.out.println("No se puede comprar");
        }
    }

    public static void main(String[] args) {
        Ejercicio8 m = new Ejercicio8();
        m.agregarProducto(new Producto("Gaseosa",5,2));
        m.insertar(10);
        m.comprar(0);
    }
}
