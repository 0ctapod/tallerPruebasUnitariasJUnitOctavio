import org.generation.Carrito;
import org.generation.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CarritoTest {

    @Test
    void checkCarritoNuevo() {
        Carrito carritoNuevo = new Carrito();
        assertTrue(carritoNuevo.cantidadDeProductos() == 0);
    }

    @Test
    void agregar1Producto() {

        Carrito carritoNuevo = new Carrito();
        Producto iphone = new Producto("Iphone", 1500000, 2);

        carritoNuevo.agregar(iphone);
        assertEquals(1, carritoNuevo.cantidadDeProductos());
    }

    @Test
    void totalCarritoCon2Productos() {

        Carrito carritoNuevo = new Carrito();
        Producto chicle = new Producto("chicle", 200, 2);
        Producto paleta = new Producto("paleta", 1000, 4);

        carritoNuevo.agregar(chicle);
        carritoNuevo.agregar(paleta);

        assertEquals(1200, carritoNuevo.calcularTotal());

    }

    @Test
    void carritoConAlMenos1Producto() {
        Carrito carritoNuevo = new Carrito();
        Producto chicle = new Producto("chicle", 200, 2);
        Producto paleta = new Producto("paleta", 1000, 4);

        carritoNuevo.agregar(paleta);
        carritoNuevo.agregar(chicle);

        assertFalse(carritoNuevo.estaVacio());
    }

    @Test
    void totalDeCarritoVacioEsCero() {
        Carrito carritoNuevo = new Carrito();
        assertEquals(0, carritoNuevo.calcularTotal());
    }

}

