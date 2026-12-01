```mermaid

classDiagram
    class CooperativaCreditoFacade {
        +processarSolicitacao(PropostaCredito proposta) String
    }

    class PropostaCreditoBuilder {
        +build() PropostaCredito
    }

    class PropostaCredito {
        <<Prototype, Observable>>
        -EstadoProposta estado
        +setEstado(EstadoProposta)
        +clone() PropostaCredito
    }

    class EstadoProposta {
        <<State>>
        +aprovar(PropostaCredito)
        +rejeitar(PropostaCredito)
    }

    class AssociadoObserver {
        <<Observer>>
        +update(Observable, Object)
    }

    class BureauProxy {
        <<Proxy>>
        +consultarScore(String cpf) double
    }

    class BureauAdapter {
        <<Adapter>>
        +converterPontos(int pontos) double
    }

    class CalculoJuros {
        <<Strategy, Template Method>>
        +calcular(double valor, int meses) double
    }

    class EncargoDecorator {
        <<Decorator>>
        +getValorTotal() double
    }

    class Aprovador {
        <<Chain of Responsibility>>
        +aprovar(PropostaCredito) boolean
    }

    class EfetivarCreditoCommand {
        <<Command>>
        +executar()
    }

    CooperativaCreditoFacade ..> BureauProxy : 1. consulta score
    BureauProxy --> BureauAdapter : delega e adapta
    CooperativaCreditoFacade ..> CalculoJuros : 2. calcula taxa
    CooperativaCreditoFacade ..> EncargoDecorator : 3. aplica seguros
    CooperativaCreditoFacade ..> Aprovador : 4. valida alçada
    CooperativaCreditoFacade ..> EfetivarCreditoCommand : 5. libera crédito
    PropostaCreditoBuilder ..> PropostaCredito : cria
    PropostaCredito --> EstadoProposta : gerencia ciclo
    PropostaCredito --> AssociadoObserver : notifica

```
