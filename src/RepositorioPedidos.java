import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class RepositorioPedidos {
    private final ConexionBD conexion;

    public RepositorioPedidos(ConexionBD conexion){
        this.conexion = conexion;

    }
    public void guardar(String nombreCliente, double total) {
        try (Connection c = conexion.obtenerConexion();
        Statement s = c.createStatement()) {

            String consulta = "INSERT INTO pedidos (cliente, total) VALUES ( '" +nombreCliente + "', " + total + ")";
            s.executeUpdate(consulta);
            System.out.println("Pedido guardado en la base de datos");

        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
        public void eliminar (int idPedido) {
        try (Connection c = conexion.obtenerConexion();
        Statement s = c.createStatement()){

            String consulta = "DELETE FROM pedidos WHERE id = " + idPedido;
            s.executeUpdate(consulta);
            System.out.println("Pedido cancelado correctamente");


        } catch (SQLException e){
            System.out.println("Error al cancelar: " +e.getMessage());
        }
    }
}
