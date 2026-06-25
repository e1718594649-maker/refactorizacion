import java.util.List;

public class GestorPedidos {
    private final RepositorioPedidos repositorio;
    private final CalculadoraPedido calculadora;
    private final GeneradorFactura facturador;
    private final NotificacionCliente aviso;

    public GestorPedidos(){
        repositorio = new RepositorioPedidos(new ConexionBD());
        calculadora = new CalculadoraPedido();
        facturador = new GeneradorFactura();
        aviso = new NotificacionCliente();

    }
    public void procesarPedido(String nombre, String correo,
                               List<String> productos,
                               List<Double> precios,
                               List<Integer> cantidades,
                               String tipoCliente) {
        if (!ValidadorCliente.esNombreValido(nombre) || !ValidadorCliente.esCorreoValido(correo)){
            aviso.avisarError();
            return;
        }
        double subtotal = calculadora.calcularSubtotal(precios, cantidades);
        double descuento = FabricaDescuentos.obtener(tipoCliente).calcular(subtotal);
        double impuesto = calculadora.calcularImpuesto(subtotal - descuento);
        double total = subtotal - descuento + impuesto;

        repositorio.guardar(nombre, total);
        facturador.guardarArchivo(nombre, productos,precios, cantidades, subtotal, descuento, impuesto, total);
        aviso.avisarExito(correo);

    }
    public void  cancelarPedido(String nombre, String correo, int idPedido){
    if (!ValidadorCliente.esNombreValido(nombre) || !ValidadorCliente.esCorreoValido(correo)){
        aviso.avisarError();
        return;


    }
    repositorio.eliminar(idPedido);

    }
}