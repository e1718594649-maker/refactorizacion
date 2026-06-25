public class NotificacionCliente {
    public void avisarExito(String correo){
        System.out.println("Aviso enviado a: " + correo + "-Pedido procesado correctamente");
    }
    public void avisarError(){
        System.out.println("No se puedo procesar: datos invalidos");
    }
}
