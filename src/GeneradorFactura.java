import java.io.FileWriter;
import java.io.IOException;
import java.util.List;


public class GeneradorFactura {
    public void guardaArchivo(String nombre,
                              List<String> productos,
                              List<Double> precios,
                              List<Integer> cantidades,
                              double subtotal,
                              double descuento,
                              double impuesto,
                              double total){

        try (FileWriter archivo = new FileWriter ( "factura_" + nombre + ".txt" )){
            archivo.write("==FACTURE===\n");
            archivo.write("cliente: " + nombre + "\nPr0oductos:\n");
            for (int i = 0; i < productos.size(); i++){
                archivo.write("-" + productos.get(i) + "| $" + precios.get(i) + " | Cant: " +cantidades.get(i) + "\n" );

            }
            archivo.write("Subtotal: $" + subtotal + "\n");
            archivo.write("Descuento: -$" + descuento + "\n");
            archivo.write("impuesto: $" + impuesto + "\n");
            archivo.write("TOTAL A PAGAR: $" + total + "\n");
            System.out.println("Factura generada correctamente");

        } catch (IOException e){
            System.out.println("Error al crear factura: " + e.getMessage());
        }
    }
}
