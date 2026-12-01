package cooperativa.encargos;

public class ValorBaseContrato implements ContratoValor {
    private double valor;
    public ValorBaseContrato(double valor) { this.valor = valor; }
    public double getValorTotal() { return valor; }
}
