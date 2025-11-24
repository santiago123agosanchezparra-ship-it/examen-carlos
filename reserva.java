 class Reserva {
    private String codigo;
    private String nombrePelicula;
    private double costoBase;

    public Reserva(String codigo, String nombrePelicula, double costoBase) {
        this.codigo = codigo;
        this.nombrePelicula = nombrePelicula;
        this.costoBase = costoBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombrePelicula() {
        return nombrePelicula;
    }

    public void setNombrePelicula(String nombrePelicula) {
        this.nombrePelicula = nombrePelicula;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public String obtenerDetalles() {
        return "Código: " + codigo + " - Película: " + nombrePelicula + " - Costo Base: " + costoBase;
    }
}

 class SalaTradicional extends Reserva {
    private int duracionMin;

    public SalaTradicional(String codigo, String nombrePelicula, double costoBase, int duracionMin) {
        super(codigo, nombrePelicula, costoBase);
        this.duracionMin = duracionMin;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }

    @Override
    public String obtenerDetalles() {
        String resultado = super.obtenerDetalles();
        resultado += " - Duración: " + duracionMin + " min";
        return resultado;
    }
}

 class Sala3D extends Reserva {
    private double valorLentes;

    public Sala3D(String codigo, String nombrePelicula, double costoBase, double valorLentes) {
        super(codigo, nombrePelicula, costoBase);
        this.valorLentes = valorLentes;
    }

    public double getValorLentes() {
        return valorLentes;
    }

    public void setValorLentes(double valorLentes) {
        this.valorLentes = valorLentes;
    }

    @Override
    public String obtenerDetalles() {
        String resultado = super.obtenerDetalles();
        resultado += " - Valor Lentes: " + valorLentes;
        return resultado;
    }
}

 class GestorReservas {
    private Reserva[] reservas;
    private int numeroActual;
    private int tamañoReservas;

    public GestorReservas(int tamañoReservas) {
        this.tamañoReservas = tamañoReservas;
        reservas = new Reserva[tamañoReservas];
        numeroActual = 0;
    }

    public void agregarReserva(Reserva reserva) {
        if (numeroActual < tamañoReservas) {
            reservas[numeroActual] = reserva;
            numeroActual += 1;
        }
    }

    public Reserva[] getReservas() {
        return reservas;
    }
}

class MisReservas {
    public static void main(String[] args) {
        GestorReservas reservas = new GestorReservas(4);
        
        // Crear 2 salas tradicionales
        Reserva sala1 = new SalaTradicional("001", "Avengers: Endgame", 12000, 180);
        Reserva sala2 = new SalaTradicional("002", "The Batman", 10000, 176);
        
        // Crear 2 salas 3D
        Reserva sala3 = new Sala3D("003", "Avatar: The Way of Water", 15000, 5000);
        Reserva sala4 = new Sala3D("004", "Spider-Man: No Way Home", 13000, 4500);

        // Agregar reservas al gestor
        reservas.agregarReserva(sala1);
        reservas.agregarReserva(sala2);
        reservas.agregarReserva(sala3);
        reservas.agregarReserva(sala4);

        double total = 0;

        // Recorrer y mostrar detalles de cada reserva
        for(int i = 0; i < reservas.getReservas().length; i++) {
            System.out.println(reservas.getReservas()[i].obtenerDetalles());
            
            // Calcular costo total según el tipo de reserva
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