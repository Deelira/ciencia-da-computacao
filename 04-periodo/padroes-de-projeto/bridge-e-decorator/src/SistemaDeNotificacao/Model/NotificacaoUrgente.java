package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.CanalEnvio;

public class NotificacaoUrgente extends Notificacao{
    public NotificacaoUrgente(CanalEnvio canal) {
        super(canal);
    }

    @Override
    protected String montarMensagem(String destinario) {
        return "Urgente: Ação necessária imediatamente!";
    }
}
