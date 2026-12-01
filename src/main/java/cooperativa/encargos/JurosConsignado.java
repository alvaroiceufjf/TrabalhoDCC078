package cooperativa.encargos;

public class JurosConsignado extends CalculoJuros {
    private static JurosConsignado instance = new JurosConsignado();
    private JurosConsignado() {}
    public static JurosConsignado getInstance() { return instance; }

    @Override
    protected double aplicarTaxa(double valor, int meses) {
        return valor * Math.pow(1.012, meses);
    }
}
