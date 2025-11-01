package logica;

public class Ingreso {
    private String numeroMesa;
    private String responsableInicial;
    private String responsableFinal;
    private boolean estado;
    private String nombrePlatillo;
    private double precioUnitario;
    private float cantidad;
    private String metodoPago;
    private double subtotal;

    public Ingreso(String numeroMesa, String responsableInicial, String responsableFinal, boolean estado, String nombrePlatillo, double precioUnitario, float cantidad, String metodoPago, double subtotal) {
        this.numeroMesa = numeroMesa;
        this.responsableInicial = responsableInicial;
        this.responsableFinal = responsableFinal;
        this.estado = estado;
        this.nombrePlatillo = nombrePlatillo;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.metodoPago = metodoPago;
        this.subtotal = subtotal;
    }

    public String getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(String nunmeroMesa) {
        this.numeroMesa = nunmeroMesa;
    }

    public String getResponsableInicial() {
        return responsableInicial;
    }

    public void setResponsableInicial(String responsableInicial) {
        this.responsableInicial = responsableInicial;
    }

    public String getResponsableFinal() {
        return responsableFinal;
    }

    public void setResponsableFinal(String responsableFinal) {
        this.responsableFinal = responsableFinal;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getNombrePlatillo() {
        return nombrePlatillo;
    }

    public void setNombrePlatillo(String nombrePlatillo) {
        this.nombrePlatillo = nombrePlatillo;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public float getCantidad() {
        return cantidad;
    }

    public void setCantidad(float cantidad) {
        this.cantidad = cantidad;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    
    
    
}
