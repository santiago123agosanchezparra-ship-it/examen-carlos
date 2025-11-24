public class MisReservas {
    public static void main(String[] args) {
        GestorReservas reservas = new GestorReservas(4);
        
       
        Reservas sala1 = new SalaTradicional("001", "Avengers: Endgame", 12000, 180);
        Reservas sala2 = new SalaTradicional("002", "The Batman", 10000, 176);
        
      
        Reservas sala3 = new Sala3D("003", "Avatar: The Way of Water", 15000, 5000);
        Reservas sala4 = new Sala3D("004", "Spider-Man: No Way Home", 13000, 4500);

       
        reservas.agregarReserva(sala1);
        reservas.agregarReserva(sala2);
        reservas.agregarReserva(sala3);
        reservas.agregarReserva(sala4);

        double total = 0;

       
        for(int i = 0; i < reservas.getReservas().length; i++) {
            System.out.println(reservas.getReservas()[i].obtenerDetalles());
            
            
            if (reservas.getReservas()[i] instanceof Sala3D) {
                Sala3D sala3D = (Sala3D) reservas.getReservas()[i];
                total += sala3D.getCostoBase() + sala3D.getValorLentes();
            } else {
                total += reservas.getReservas()[i].getCostoBase();
            }
        }
        
        System.out.println("Total: " + total);
    }
}