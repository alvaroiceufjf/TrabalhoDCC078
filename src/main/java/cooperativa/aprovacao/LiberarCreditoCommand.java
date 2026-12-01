package cooperativa.aprovacao;

import cooperativa.credito.PropostaCredito;

public class LiberarCreditoCommand implements Command {
    private PropostaCredito proposta;
    private double valorFinal;

    public LiberarCreditoCommand(PropostaCredito proposta, double valorFinal) {
        this.proposta = proposta;
        this.valorFinal = valorFinal;
    }

    @Override
    public String executar() {
        proposta.aprovar();
        return String.format("Crédito aprovado para CPF %s. Total a pagar: R$ %.2f", proposta.getCpf(), valorFinal);
    }
}