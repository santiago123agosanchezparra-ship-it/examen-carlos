public class GestorReservas {
    private Reservas[] reservas;
    private int numeroActual;
    private int tamañoReservas;

    public GestorReservas(int tamañoReservas) {
        this.tamañoReservas = tamañoReservas;
        reservas = new Reservas[tamañoReservas];
        numeroActual = 0;
    }

    public void agregarReserva(Reservas reserva) {
        if (numeroActual < tamañoReservas) {
            reservas[numeroActual] = reserva;
            numeroActual += 1;
        }
    }

    public Reservas[] getReservas() {
        return reservas;
    }
}