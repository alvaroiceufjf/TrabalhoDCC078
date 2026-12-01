package cooperativa.credito;

public class EstadoEmAnalise implements EstadoProposta {
    public String getNome() { return "EM_ANALISE"; }
    public void aprovar(PropostaCredito proposta) { proposta.setEstado(new EstadoAprovada()); }
    public void rejeitar(PropostaCredito proposta) { proposta.setEstado(new EstadoRejeitada()); }
}
