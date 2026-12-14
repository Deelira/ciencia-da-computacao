package SistemaDeNotificacao;

import SistemaDeNotificacao.Model.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Notificacao n1 = new NotificacaoUrgente(new WhatsAppCanal());
        Notificacao n2 = new NotificacaoCobranca(new EmailCanal(), 249.90);
        Notificacao n3 = new NotificacaoSimples(new SmsCanal());

        n1.notificar("+55 83 9999-9999");
        n2.notificar("cliente@email.com");
        n3.notificar("+55 88 9999-9999");
    }
}