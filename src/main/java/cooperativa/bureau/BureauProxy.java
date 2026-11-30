package cooperativa.bureau;

import java.util.HashMap;
import java.util.Map;

public class BureauProxy implements IConsultaScore {
    private BureauAdapter adapter = new BureauAdapter();
    private Map<String, Double> cache = new HashMap<>();

    @Override
    public double consultar(String cpf) {
        if (!cache.containsKey(cpf)) {
            cache.put(cpf, adapter.consultar(cpf));
        }
        return cache.get(cpf);
    }
}