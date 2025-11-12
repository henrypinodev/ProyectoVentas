package model;

import java.util.Date;

public class Venta {

    private int numeroVenta;
    Producto[] productos = new Producto[4];
    private String cliente;
    private Date fecha;

    public Venta(int numeroVenta, String cliente, Date fecha) {
        this.numeroVenta = numeroVenta;
        this.cliente = cliente;
        this.fecha = fecha;
    }

    public void agregarProducto(Producto producto) {
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] == null) {
                productos[i] = producto;
                break;

            }
        }
    }

    public double calcularTotal() {
        double sumtotal = 0;
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                sumtotal = productos[i].getPrecio() + sumtotal;
            }
        }

            /* for (Producto p : productos) {
        if (p != null && p.getPrecio() != null) {
            sumtotal += p.getPrecio();
        }
    }  */


        return sumtotal;
    }

    public void mostrarDetalle(){
        System.out.println("Numero Boleta: "+numeroVenta);
        System.out.println("Nombre Cliente: "+ cliente);
        System.out.println("Fecha de emisión: "+fecha);
        for (int i = 0; i < productos.length; i++){

            if (productos[i] != null){

                System.out.println("Nombre Producto: "+productos[i].getNombre());
                System.out.println("Valor producto: "+productos[i].getPrecio());

            }
        }
        System.out.println(calcularTotal());
    }


}

