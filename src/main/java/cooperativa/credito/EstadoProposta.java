package cooperativa.credito;

public interface EstadoProposta {
    String getNome();
    void aprovar(PropostaCredito proposta);
    void rejeitar(PropostaCredito proposta);
}
