package ExamenPrácticodePOO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorPedidos gestor = new GestorPedidos();
        
        System.out.println("BIENVENIDO A FOODIE DELIVERY");
        System.out.println("Sistema de Gestion de Pedidos\n");
        
        cargarDatosEjemplo(gestor);
        
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            switch (opcion) {
                case 1:
                    agregarPlatoComida(scanner, gestor);
                    break;
                case 2:
                    agregarBebida(scanner, gestor);
                    break;
                case 3:
                    gestor.mostrarPedido();
                    break;
                case 4:
                    System.out.println("\nResumen del Pedido:");
                    System.out.println("Total de items: " + gestor.cantidadItems());
                    System.out.printf("Total a pagar: $%.2f%n", gestor.calcularTotal());
                    break;
                case 5:
                    System.out.println("\nGracias por usar Foodie Delivery!");
                    break;
                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }
            
            if (opcion != 5) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
            
        } while (opcion != 5);
        
        scanner.close();
    }
    
    private static void cargarDatosEjemplo(GestorPedidos gestor) {
        PlatoComida plato1 = new PlatoComida("P001", "Pizza Margarita", 12.50, true);
        PlatoComida plato2 = new PlatoComida("P002", "Hamburguesa Clasica", 15.00, false);
        PlatoComida plato3 = new PlatoComida("P003", "Ensalada Cesar", 10.50, true);
        
        Bebida bebida1 = new Bebida("B001", "Coca-Cola", 3.50, 500);
        Bebida bebida2 = new Bebida("B002", "Agua Mineral", 2.00, 750);
        Bebida bebida3 = new Bebida("B003", "Jugo de Naranja", 4.00, 350);
        
        gestor.agregarItem(plato1);
        gestor.agregarItem(plato2);
        gestor.agregarItem(plato3);
        gestor.agregarItem(bebida1);
        gestor.agregarItem(bebida2);
        gestor.agregarItem(bebida3);
        
        System.out.println("Datos de ejemplo cargados correctamente\n");
    }
    
    private static void mostrarMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           MENU PRINCIPAL");
        System.out.println("=".repeat(40));
        System.out.println("1. Agregar Plato de Comida");
        System.out.println("2. Agregar Bebida");
        System.out.println("3. Mostrar Pedido Completo");
        System.out.println("4. Ver Resumen del Pedido");
        System.out.println("5. Salir");
        System.out.println("=".repeat(40));
    }
    
    private static void agregarPlatoComida(Scanner scanner, GestorPedidos gestor) {
        System.out.println("\nAGREGAR PLATO DE COMIDA");
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Precio: $");
        double precio = scanner.nextDouble();
        System.out.print("Es vegetariano? (1=Si / 0=No): ");
        int esVeg = scanner.nextInt();
        boolean esVegetariano = (esVeg == 1);
        
        PlatoComida plato = new PlatoComida(id, nombre, precio, esVegetariano);
        gestor.agregarItem(plato);
    }
    
    private static void agregarBebida(Scanner scanner, GestorPedidos gestor) {
        System.out.println("\nAGREGAR BEBIDA");
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Precio: $");
        double precio = scanner.nextDouble();
        System.out.print("Volumen (ml): ");
        int volumen = scanner.nextInt();
        
        Bebida bebida = new Bebida(id, nombre, precio, volumen);
        gestor.agregarItem(bebida);
    }
}