public class ValidadorCliente {
    public static boolean esNombreValido(String nombre){
        return nombre  != null&& !nombre.trim().isEmpty();
    }
    public static boolean esCorrectivoValido(String correo){
        return correo != null && correo.contains("@");
    }
}