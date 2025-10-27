package logica;

public class Ingreso {
    String nunmeroMesa;
    String responsableInicial;
    String responsableFinal;
    boolean estado;
    String nombrePedido;
    double precioUnitario;
    float cantidad;
    String metodoPago;
    double subtotal;

    public Ingreso(String nunmeroMesa, String responsableInicial, boolean estado, String nombrePedido, double precioUnitario, float cantidad, String metodoPago, double subtotal) {
        this.nunmeroMesa = nunmeroMesa;
        this.responsableInicial = responsableInicial;
        this.estado = estado;
        this.nombrePedido = nombrePedido;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.metodoPago = metodoPago;
        this.subtotal = subtotal;
    }
    
    
}
