import java.util.List;

public class CalculadoraPedido {
    public double calcularSubtotal(List<Double> precios, List<Integer> cantidades){
        double total = 0;
        for (int i = 0; i < precios.size(); i++){
         total  += precios.get(i) * cantidades.get(i);
        }
      return total ;
    }
    public double calcularImpuesto(double monto) {
        return monto * 0.12;
    }
}