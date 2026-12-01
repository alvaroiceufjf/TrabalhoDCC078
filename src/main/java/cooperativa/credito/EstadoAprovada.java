package cooperativa.credito;

public class EstadoAprovada implements EstadoProposta {
    public String getNome() { return "APROVADA"; }
    public void aprovar(PropostaCredito proposta) { throw new IllegalStateException("Já aprovada"); }
    public void rejeitar(PropostaCredito proposta) { throw new IllegalStateException("Não pode rejeitar aprovada"); }
}
