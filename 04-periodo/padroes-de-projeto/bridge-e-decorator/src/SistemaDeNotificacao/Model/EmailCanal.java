package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.CanalEnvio;

public class EmailCanal implements CanalEnvio {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("[EMAIL : %s] %s%n", destinatario, mensagem);
    }

    @Override
    public String getNome() {
        return "E-mail";
    }
}
