package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.CanalEnvio;

public abstract class Notificacao {
    protected final CanalEnvio canal;

    protected Notificacao(CanalEnvio canal) {
        this.canal = canal;
    }

    public void notificar(String destinatario) {
        String mensagem = montarMensagem(destinatario);
        canal.enviar(destinatario,mensagem);
    }

    protected abstract String montarMensagem (String destinario);

}
