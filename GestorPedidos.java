package ExamenPrácticodePOO;

import java.util.ArrayList;

public class GestorPedidos {
    private ArrayList<ItemMenu> itemsPedido;
    
    public GestorPedidos() {
        itemsPedido = new ArrayList<>();
    }
    
    // Método para agregar items al pedido
    public void agregarItem(ItemMenu item) {
        itemsPedido.add(item);
        System.out.println("✅ Item agregado: " + item.getNombre());
    }
    
    // Método para mostrar todos los items del pedido
    public void mostrarPedido() {
        if (itemsPedido.isEmpty()) {
            System.out.println("🛒 El pedido está vacío");
            return;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                   PEDIDO FOODIE DELIVERY");
        System.out.println("=".repeat(60));
        
        double total = 0;
        int contador = 1;
        
        for (ItemMenu item : itemsPedido) {
            System.out.println(contador + ". " + item.obtenerDetalles());
            total += item.getPrecio();
            contador++;
        }
        
        System.out.println("-".repeat(60));
        System.out.printf("TOTAL A PAGAR: $%.2f%n", total);
        System.out.println("=".repeat(60));
    }
    
    // Método adicional para obtener el total
    public double calcularTotal() {
        double total = 0;
        for (ItemMenu item : itemsPedido) {
            total += item.getPrecio();
        }
        return total;
    }
    
    // Método para contar items en el pedido
    public int cantidadItems() {
        return itemsPedido.size();
    }
}