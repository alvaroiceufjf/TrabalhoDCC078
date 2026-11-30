package cooperativa.bureau;

public class BureauAdapter implements IConsultaScore {
    private BureauExternoLegado bureau = new BureauExternoLegado();

    @Override
    public double consultar(String cpf) {
        return bureau.buscarPontuacao(cpf) / 100.0;
    }
}
