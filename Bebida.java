package ExamenPrácticodePOO;

public class Bebida extends ItemMenu {
    private int volumenML;
    
    public Bebida(String id, String nombre, double precio, int volumenML) {
        super(id, nombre, precio);
        this.volumenML = volumenML;
    }
    
    // Getter adicional
    public int getVolumenML() {
        return volumenML;
    }
    
    // Setter adicional
    public void setVolumenML(int volumenML) {
        this.volumenML = volumenML;
    }
    
    @Override
    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles();
        return detallesBase + ", Volumen: " + volumenML + "ml";
    }
}