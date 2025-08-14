import java.time.LocalDate;
import java.util.ArrayList;

public class Factura {
    private String letra;
    private int numero;
    private double recargo;
    private String tipoPago;
    private double totalItems;
    private double totalFinal;
    private LocalDate fecha;
    private ArrayList<DetalleFactura> detalleFacturas;
    private Cliente cliente;


    public Factura() {
    }

    public Factura(String letra, int numero, double recargo, String tipoPago, double totalItems, double totalFinal, LocalDate fecha, Cliente cliente) {
        this.letra = letra;
        this.numero = numero;
        this.recargo = recargo;
        this.tipoPago = tipoPago;
        this.totalItems = totalItems;
        this.totalFinal = totalFinal;
        this.fecha = fecha;
        this.detalleFacturas = new ArrayList<>();
        this.cliente = cliente;
    }


    public String getLetra() {
        return letra;
    }
    public void setLetra(String letra) {
        this.letra = letra;
    }
    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public double getRecargo() {
        return recargo;
    }
    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }
    public String getTipoPago() {
        return tipoPago;
    }
    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }
    public double getTotalItems() {
        return totalItems;
    }
    public void setTotalItems(double totalItems) {
        this.totalItems = totalItems;
    }
    public double getTotalFinal() {
        return totalFinal;
    }
    public void setTotalFinal(double totalFinal) {
        this.totalFinal = totalFinal;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public ArrayList<DetalleFactura> getDetalleFacturas() {
        return detalleFacturas;
    }
    public void setDetalleFacturas(ArrayList<DetalleFactura> detalleFacturas) {
        this.detalleFacturas = detalleFacturas;
    }

    public void agregarDetalle(Articulo articulo, int cantidad) {
        DetalleFactura detalle = new DetalleFactura(cantidad,articulo);
        detalleFacturas.add(detalle);
        calcularTotales();
    }


    public void calcularTotales() {

        totalItems = 0;
        for (DetalleFactura d : detalleFacturas) {
            totalItems += d.getSubtotal();
        }
        if (tipoPago.equalsIgnoreCase("c")){
            recargo = 0;
        } else if (tipoPago.equalsIgnoreCase("td")){
            recargo = totalItems * 0.05;
        } else if (tipoPago.equalsIgnoreCase("tc")){
            recargo = totalItems * 0.10;
        } else {
        }
        totalFinal = totalItems + recargo;
    }

    public ArrayList<DetalleFactura> getDetalles() {
        return detalleFacturas;
    }



}
