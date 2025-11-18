package ExamenPrácticodePOO;

public class ItemMenu {
    private String id;
    private String nombre;
    private double precio;
    
    // Constructor
    public ItemMenu(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }
    
    // Getters
    public String getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    // Método para obtener detalles
    public String obtenerDetalles() {
        return "ID: " + id + ", Nombre: " + nombre + ", Precio: $" + precio;
    }
}