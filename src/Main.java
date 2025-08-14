import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1. Datos del cliente
        System.out.println("Ingrese el nombre del cliente:");
        String nombre = in.nextLine();
        System.out.print("Razón Social: ");
        String razon = in.nextLine();
        System.out.print("CUIT: ");
        long cuit = Long.parseLong(in.nextLine());
        System.out.print("Número de cliente: ");
        int nroCliente = Integer.parseInt(in.nextLine());

        Cliente cliente1 = new Cliente(nroCliente, razon, cuit);

        // 2. Datos de la factura
        System.out.print("Letra de factura: ");
        String letra = in.nextLine().toUpperCase();
        System.out.print("Número de factura: ");
        int nroFactura = Integer.parseInt(in.nextLine());
        System.out.print("Tipo de pago (C, TD, TC): ");
        boolean encontrado = true;
        while (encontrado) {
            System.out.print("Tipo de pago (C, TD, TC): ");
            String tipoPago = in.nextLine().toUpperCase();
            if (tipoPago .equalsIgnoreCase("c")||tipoPago .equalsIgnoreCase("TD")||tipoPago .equalsIgnoreCase("TC")) {
                encontrado = false;
            } else {
                System.out.println("Intente nuevamente: ");
            }

        }

        Factura factura = new Factura("A", 123, 10, "QR", 5.0, 3000.0, LocalDate.of(2025,06,15), cliente1);

        // 3. Cargar artículos
        System.out.print("Cantidad de artículos: ");
        int cantidadArt = Integer.parseInt(in.nextLine());

        for (int i = 0; i < cantidadArt; i++) {
            System.out.print("Código del artículo: ");
            int codigo = Integer.parseInt(in.nextLine());

            Articulo art = RepositorioArticulos.buscarPorCodigo(codigo);

            if (art != null) {
                System.out.print("Cantidad (" + art.getUnidadMedida() + "): ");
                int cant = Integer.parseInt(in.nextLine());
                factura.agregarDetalle(art, cant);
            } else {
                System.out.println("Artículo no encontrado.");
                i--; // para repetir la carga de este ítem
            }
        }
        cliente1.addFactura(factura);

        // 4. Mostrar la factura
        System.out.println("\n=== FACTURA ===");
        System.out.println("Cliente: " + cliente1.getRazonSocial());
        System.out.println("CUIT: " + cliente1.getCuit());
        System.out.println("Número: " + factura.getLetra() + "-" + factura.getNumero());
        System.out.println("Fecha: " + factura.getFecha());
        System.out.println("Tipo de pago: " + factura.getTipoPago());

        System.out.println("\nDetalle:");
        for (DetalleFactura d : factura.getDetalles()) {
            System.out.println(d.getArticulo().getCodigo() + " - " +
                    d.getArticulo().getDenominacion() + " - " +
                    d.getCantidad() + " x $" +
                    d.getArticulo().getPrecio() + " = $" +
                    d.getSubtotal());
        }

        System.out.println("Total items: $" + factura.getTotalItems());
        System.out.println("Recargo: $" + factura.getRecargo());
        System.out.println("TOTAL FINAL: $" + factura.getTotalFinal());

        in.close();
    }

    }

