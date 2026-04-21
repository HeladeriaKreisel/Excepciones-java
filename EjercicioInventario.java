//Dilan Correa
import java.util.ArrayList;

// 1. Definición de las excepciones personalizadas 
class ProductoNoEncontradoException extends Exception {
    public ProductoNoEncontradoException(String msg) { super(msg); }
}

class StockAgotadoException extends Exception {
    public StockAgotadoException(String msg) { super(msg); }
}

// 2. Clase Producto con nombre y stock 
class Producto {
    String nombre;
    int stock;
    Producto(String nombre, int stock) { 
        this.nombre = nombre; 
        this.stock = stock; 
    }
}

// 3. Clase Almacen que gestiona la lista 
class Almacen {
    private ArrayList<Producto> lista = new ArrayList<>(); 

    public void agregar(Producto p) { 
        lista.add(p); 
    }

    public void venderProducto(String nombre, int cantidad) throws ProductoNoEncontradoException, StockAgotadoException {
        for (Producto p : lista) {
            if (p.nombre.equalsIgnoreCase(nombre)) {
                // Si la cantidad pedida es mayor al stock, lanza la segunda excepción 
                if (p.stock < cantidad) throw new StockAgotadoException("Stock insuficiente para " + nombre); 
                
                p.stock -= cantidad;
                System.out.println("Venta exitosa: Se vendieron " + cantidad + " unidades de " + nombre);
                return;
            }
        }
        // Si el nombre no existe, lanza la primera excepción 
        throw new ProductoNoEncontradoException("El producto '" + nombre + "' no existe en el inventario."); 
    }
}

// 4. CLASE PRINCIPAL
public class EjercicioInventario {
    public static void main(String[] args) {
        Almacen miAlmacen = new Almacen();
        
        // Agregamos algunos productos de prueba
        miAlmacen.agregar(new Producto("Laptop", 5));
        miAlmacen.agregar(new Producto("Mouse", 10));

        try {
            System.out.println("--- Intentando venta exitosa ---");
            miAlmacen.venderProducto("Laptop", 2); // Esto debería funcionar

            System.out.println("\n--- Intentando vender algo que no existe ---");
            miAlmacen.venderProducto("Teclado", 1); // Lanza ProductoNoEncontradoException

        } catch (ProductoNoEncontradoException | StockAgotadoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        try {
            System.out.println("\n--- Intentando vender más de lo que hay ---");
            miAlmacen.venderProducto("Mouse", 50); // Lanza StockAgotadoException
        } catch (ProductoNoEncontradoException | StockAgotadoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}