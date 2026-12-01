package cooperativa.aprovacao;

public class GerenteAprovador extends Aprovador {
    public boolean aprovar(double valor) {
        if (valor <= 50000) return true;
        return proximo != null && proximo.aprovar(valor);
    }
}
