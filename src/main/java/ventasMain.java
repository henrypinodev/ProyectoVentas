import model.Producto;
import model.Producto;
import model.Venta;

import java.util.Date;

public class ventasMain {
    public static void main(String[] args) {

        Venta venta1 = new Venta(12,"Mauricio",new Date());
        venta1.agregarProducto(new Producto("Chocapic", 1590));
        venta1.agregarProducto(new Producto("Quix", 1000));
        venta1.agregarProducto(new Producto("Harina",1190));

        venta1.mostrarDetalle();

    }
}
