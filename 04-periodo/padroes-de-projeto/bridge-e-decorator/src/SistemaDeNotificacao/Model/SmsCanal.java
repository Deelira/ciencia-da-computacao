package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.CanalEnvio;

public class SmsCanal implements CanalEnvio {
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("[SMS : %s] %s%n", destinatario, mensagem);
    }

    @Override
    public String getNome() {
        return "SMS";
    }
}
