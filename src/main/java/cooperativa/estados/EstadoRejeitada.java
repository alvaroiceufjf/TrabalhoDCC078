package cooperativa.estados;

public class EstadoRejeitada implements EstadoProposta {
    public String getNome() { return "REJEITADA"; }
    public void aprovar(PropostaCredito proposta) { throw new IllegalStateException("Não pode aprovar rejeitada"); }
    public void rejeitar(PropostaCredito proposta) { throw new IllegalStateException("Já rejeitada"); }
}
