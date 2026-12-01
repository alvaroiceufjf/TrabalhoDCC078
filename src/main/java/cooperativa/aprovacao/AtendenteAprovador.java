package cooperativa.aprovacao;

public class AtendenteAprovador extends Aprovador {
    public boolean aprovar(double valor) {
        if (valor <= 5000) return true;
        return proximo != null && proximo.aprovar(valor);
    }
}