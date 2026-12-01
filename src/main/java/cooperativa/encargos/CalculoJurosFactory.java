package cooperativa.encargos;

public class CalculoJurosFactory {
    public static CalculoJuros obter(String modalidade) {
        if ("CONSIGNADO".equalsIgnoreCase(modalidade)) return JurosConsignado.getInstance();
        if ("PESSOAL".equalsIgnoreCase(modalidade)) return JurosPessoal.getInstance();
        throw new IllegalArgumentException("Modalidade desconhecida");
    }
}
