package cooperativa.aprovacao;

public abstract class Aprovador {
    protected Aprovador proximo;
    public void setProximo(Aprovador proximo) { this.proximo = proximo; }
    public abstract boolean aprovar(double valor);
}
