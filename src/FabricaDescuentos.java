public class FabricaDescuentos {
    public static EstrategiaDescuento obtener (String tipoCliente) {
        return switch (tipoCliente.toUpperCase()) {
            case "VIP" -> new DescuentoVIP();
            case "FRECUENTE" -> new DescuentoFrecuente();
            case "REGULAR" -> new DescuentoRegular();
            default ->  new DescuentoNuevo();
        };
    }
}
