package cooperativa.bureau;

public class BureauExternoLegado {
    public int buscarPontuacao(String cpf) {
        return cpf.endsWith("99") ? 300 : 850;
    }
}
