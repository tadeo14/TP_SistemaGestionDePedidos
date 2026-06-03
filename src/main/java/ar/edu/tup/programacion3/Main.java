package ar.edu.tup.programacion3;

import ar.edu.tup.programacion3.entities.*;
import ar.edu.tup.programacion3.enums.Estado;
import ar.edu.tup.programacion3.enums.FormaPago;
import ar.edu.tup.programacion3.enums.Rol;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // --- Datos de prueba ---
        Categoria comida = new Categoria(1L, "Comida", "Productos alimenticios");
        Categoria bebida = new Categoria(2L, "Bebida", "Bebidas varias");

        Producto pancho = new Producto(1L, "Pancho", 500.0, "Pancho con pan", 10, "pancho.jpg", true);
        pancho.getCategorias().add(comida);

        Producto cocaCola = new Producto(2L, "Coca Cola", 800.0, "Bebida gaseosa 500ml", 3, "coca.jpg", true);
        cocaCola.getCategorias().add(bebida);

        Producto hamburguesa = new Producto(3L, "Hamburguesa", 1200.0, "Hamburguesa completa", 4, "burger.jpg", true);
        hamburguesa.getCategorias().add(comida);

        Producto agua = new Producto(4L, "Agua mineral", 300.0, "Agua sin gas 500ml", 2, "agua.jpg", false);
        agua.getCategorias().add(bebida);

        Producto papas = new Producto(5L, "Papas fritas", 600.0, "Porción de papas", 8, "papas.jpg", true);
        papas.getCategorias().add(comida);

        List<Producto> productos = Arrays.asList(pancho, cocaCola, hamburguesa, agua, papas);

        Usuario usuario = new Usuario(1L, "Juan", "Perez", "juan@mail.com", "1122334455", "1234", Rol.USUARIO);

        Pedido pedido = new Pedido(1L, LocalDate.now(), Estado.CONFIRMADO, FormaPago.EFECTIVO, usuario);
        pedido.addDetallePedido(2, pancho);
        pedido.addDetallePedido(2, cocaCola);
        pedido.addDetallePedido(1, hamburguesa);

        // -------------------------------------------------------
        // 1) Calcular el total del pedido (usando streams en Pedido)
        // -------------------------------------------------------
        System.out.println("=== 1) TOTAL DEL PEDIDO ===");
        pedido.calcularTotal();
        System.out.println("Total del pedido #" + pedido.getId() + ": $" + pedido.getTotal());
        System.out.println();

        // -------------------------------------------------------
        // 2) Mostrar productos disponibles
        // -------------------------------------------------------
        System.out.println("=== 2) PRODUCTOS DISPONIBLES ===");
        productos.stream()
                .filter(Producto::getDisponible)
                .forEach(p -> System.out.println("  - " + p.getNombre() + " | Precio: $" + p.getPrecio() + " | Stock: " + p.getStock()));
        System.out.println();

        // -------------------------------------------------------
        // 3) Cantidad total de ítems en el pedido
        // -------------------------------------------------------
        System.out.println("=== 3) CANTIDAD DE ÍTEMS EN EL PEDIDO ===");
        int totalItems = pedido.getDetalles().stream()
                .mapToInt(DetallePedido::getCantidad)
                .sum();
        System.out.println("El pedido contiene " + totalItems + " ítems en total.");
        pedido.getDetalles().forEach(d ->
                System.out.println("  - " + d.getCantidad() + "x " + d.getProducto().getNombre()));
        System.out.println();

        // -------------------------------------------------------
        // 4) Productos con stock menor a 5
        // -------------------------------------------------------
        System.out.println("=== 4) PRODUCTOS CON STOCK MENOR A 5 ===");
        productos.stream()
                .filter(p -> p.getStock() < 5)
                .forEach(p -> System.out.println("  - " + p.getNombre() + " | Stock actual: " + p.getStock()));
    }
}
