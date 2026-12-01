package cooperativa.encargos;

public abstract class CalculoJuros {
    public final double calcularMontante(double valor, int meses) {
        if (valor <= 0 || meses <= 0) throw new IllegalArgumentException("Parâmetros inválidos");
        return aplicarTaxa(valor, meses);
    }
    protected abstract double aplicarTaxa(double valor, int meses);
}
