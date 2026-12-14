package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.CanalEnvio;

public class WhatsAppCanal implements CanalEnvio {
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("[WhatsApp : %s] %s%n", destinatario, mensagem);
    }

    @Override
    public String getNome() {
        return "WhatsApp";
    }
}
