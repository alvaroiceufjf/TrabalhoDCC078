package cooperativa;


import cooperativa.aprovacao.*;
import cooperativa.bureau.*;
import cooperativa.credito.*;
import cooperativa.encargos.*;

public class CooperativaCreditoFacade {
    private IConsultaScore bureauProxy = new BureauProxy();
    private Aprovador cadeiaAprovacao;

    public CooperativaCreditoFacade() {
        Aprovador atendente = new AtendenteAprovador();
        Aprovador gerente = new GerenteAprovador();
        atendente.setProximo(gerente);
        this.cadeiaAprovacao = atendente;
    }

    public String processarSolicitacao(PropostaCredito proposta) {
        double score = bureauProxy.consultar(proposta.getCpf());
        if (score < 5.0) {
            proposta.rejeitar();
            return "Crédito rejeitado: Score insuficiente (" + score + ")";
        }

        if (!cadeiaAprovacao.aprovar(proposta.getValor())) {
            proposta.rejeitar();
            return "Crédito rejeitado: Valor acima da alçada permitida";
        }

        CalculoJuros strategy = CalculoJurosFactory.obter(proposta.getModalidade());
        double montante = strategy.calcularMontante(proposta.getValor(), proposta.getParcelas());

        ContratoValor contrato = new ValorBaseContrato(montante);
        if (proposta.isComSeguro()) {
            contrato = new SeguroPrestamistaDecorator(contrato);
        }

        Command comandoLiberacao = new LiberarCreditoCommand(proposta, contrato.getValorTotal());
        return comandoLiberacao.executar();
    }
}
