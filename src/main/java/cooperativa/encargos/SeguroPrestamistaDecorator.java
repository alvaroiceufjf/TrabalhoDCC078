package cooperativa.encargos;

public class SeguroPrestamistaDecorator implements ContratoValor {
    private ContratoValor contrato;
    public SeguroPrestamistaDecorator(ContratoValor contrato) { this.contrato = contrato; }
    public double getValorTotal() { return contrato.getValorTotal() * 1.03; }
}