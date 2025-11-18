package ExamenPrácticodePOO;

public class PlatoComida extends ItemMenu {
    private boolean esVegetariano;
    
    public PlatoComida(String id, String nombre, double precio, boolean esVegetariano) {
        super(id, nombre, precio);
        this.esVegetariano = esVegetariano;
    }
    
    // Getter adicional
    public boolean isEsVegetariano() {
        return esVegetariano;
    }
    
    // Setter adicional
    public void setEsVegetariano(boolean esVegetariano) {
        this.esVegetariano = esVegetariano;
    }
    
    @Override
    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles();
        String tipo = esVegetariano ? "Sí" : "No";
        return detallesBase + ", Vegetariano: " + tipo;
    }
}