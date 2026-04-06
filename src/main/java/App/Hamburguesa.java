package App;

public class Hamburguesa {

    private String nombreCliente;
    private String tipoPan;
    private String tipoCarne;
    private int cantidadCarne;
    private boolean tieneQueso;
    private boolean tieneTocineta;
    private String tamano;
    private double precio;

    public Hamburguesa(String nombreCliente, String tipoPan, String tipoCarne, int cantidadCarne,
                       boolean tieneQueso, boolean tieneTocineta, String tamano, double precio) {
        this.nombreCliente = nombreCliente;
        this.tipoPan = tipoPan;
        this.tipoCarne = tipoCarne;
        this.cantidadCarne = cantidadCarne;
        this.tieneQueso = tieneQueso;
        this.tieneTocineta = tieneTocineta;
        this.tamano = tamano;
        this.precio = precio;
    }

    public void mostrarInformacion() {
        System.out.println("--- DETALLE DEL PEDIDO ---");
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Pan: " + tipoPan + " | Carne: " + tipoCarne + " (Cantidad: " + cantidadCarne + ")");
        System.out.println("Extras -> Queso: " + (tieneQueso ? "SÍ" : "NO") + " | Tocineta: " + (tieneTocineta ? "SÍ" : "NO"));
        System.out.println("Tamaño: " + tamano);
        System.out.println("Precio Total: $" + precio);
        System.out.println("---------------------------\n");
    }
}