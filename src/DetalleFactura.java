public class DetalleFactura {
    private int cantidad;
    private double subtotal;
    private Articulo articulo;

    public DetalleFactura() {
    }

    public DetalleFactura(int cantidad,  Articulo articulo) {
        this.cantidad = cantidad;
        this.subtotal = articulo.getPrecio() *  cantidad;
        this.articulo = articulo;
    }

    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public double getSubtotal() {
        return subtotal;
    }
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    public Articulo getArticulo() {
        return articulo;
    }
    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }
}
