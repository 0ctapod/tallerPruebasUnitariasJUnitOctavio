import org.generation.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void checkPrecio() {
        Producto productoDePrueba = new Producto("Producto 1", 10000, 19);
        assertEquals(10000, productoDePrueba.getPrecio());
    }

    @Test
    void productoConStockEstaDisponible() {
        Producto productoConStock = new Producto("Producto 2", 1000, 3);
        assertTrue(productoConStock.estaDisponible());
    }

    @Test
    void productoSinStockNoEstaDisponible() {
        Producto productoSinStock = new Producto("Producto 3", 5000, 0);
        assertFalse(productoSinStock.estaDisponible());
    }

    @Test
    void reducirStockDisminuyeStock() {
        Producto productoDePrueba = new Producto("Producto 4", 3000, 8);
        productoDePrueba.reducirStock(3);
        assertEquals(5, productoDePrueba.getStock());
    }

    @Test
    void reducirStockCantidadInvalida() {
        Producto productoDePrueba = new Producto("Producto a reducir", 5000, 9);
        assertThrows(IllegalArgumentException.class, () -> {
            productoDePrueba.reducirStock(20);
        });
    }

    @Test
    void crearProductoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            Producto productoPrecioNegativo = new Producto("Producto Invalido", -2000, 12);
        });
    }

    //! Tarea 3
    // Este test prueba que no se pueda crear un producto con stock negativo, es decir stock <0.
    // Usa AssertThrow porque espera que el contructor de clase lance un IllegalArgumentException al definir el stock < 0.
    // Se espera obtener un IllegalArgumentException
    @Test
    void productoConStockNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            Producto productoStockNegativo = new Producto("Producto invalido", 2000, -12);
        });
    }

}
