package cooperativa.credito;

import java.util.Observable;
import java.util.Observer;

public class PropostaCredito extends Observable implements Cloneable {
    private String cpf;
    private double valor;
    private int parcelas;
    private String modalidade;
    private boolean comSeguro;
    private EstadoProposta estado;

    public PropostaCredito() {
        this.estado = new EstadoEmAnalise();
    }

    public void setEstado(EstadoProposta novoEstado) {
        this.estado = novoEstado;
        setChanged();
        notifyObservers(novoEstado.getNome());
    }

    public void aprovar() { estado.aprovar(this); }
    public void rejeitar() { estado.rejeitar(this); }
    public String getStatus() { return estado.getNome(); }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public int getParcelas() { return parcelas; }
    public void setParcelas(int parcelas) { this.parcelas = parcelas; }
    public String getModalidade() { return modalidade; }
    public void setModalidade(String modalidade) { this.modalidade = modalidade; }
    public boolean isComSeguro() { return comSeguro; }
    public void setComSeguro(boolean comSeguro) { this.comSeguro = comSeguro; }

    @Override
    public PropostaCredito clone() throws CloneNotSupportedException {
        PropostaCredito clone = (PropostaCredito) super.clone();
        clone.estado = new EstadoEmAnalise();
        return clone;
    }
}
