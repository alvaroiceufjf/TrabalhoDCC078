package cooperativa.associado;

import java.util.Observable;
import java.util.Observer;

public class AssociadoNotificacao implements Observer {
    private String ultimaMensagem;

    @Override
    public void update(Observable o, Object arg) {
        this.ultimaMensagem = "Notificação: Proposta mudou para " + arg;
    }

    public String getUltimaMensagem() { return ultimaMensagem; }
}