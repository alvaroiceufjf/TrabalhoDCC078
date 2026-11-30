package cooperativa.credito;

public class PropostaCreditoBuilder {
    private PropostaCredito proposta = new PropostaCredito();

    public PropostaCreditoBuilder setCpf(String cpf) { proposta.setCpf(cpf); return this; }
    public PropostaCreditoBuilder setValor(double valor) { proposta.setValor(valor); return this; }
    public PropostaCreditoBuilder setParcelas(int parcelas) { proposta.setParcelas(parcelas); return this; }
    public PropostaCreditoBuilder setModalidade(String modalidade) { proposta.setModalidade(modalidade); return this; }
    public PropostaCreditoBuilder setComSeguro(boolean comSeguro) { proposta.setComSeguro(comSeguro); return this; }

    public PropostaCredito build() {
        if (proposta.getCpf() == null || proposta.getValor() <= 0) {
            throw new IllegalArgumentException("Dados da proposta inválidos");
        }
        return proposta;
    }
}
