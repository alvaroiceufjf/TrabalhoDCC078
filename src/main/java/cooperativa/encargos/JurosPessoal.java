package cooperativa.encargos;

public class JurosPessoal extends CalculoJuros {
    private static JurosPessoal instance = new JurosPessoal();
    private JurosPessoal() {}
    public static JurosPessoal getInstance() { return instance; }

    @Override
    protected double aplicarTaxa(double valor, int meses) {
        return valor * Math.pow(1.025, meses);
    }
}
