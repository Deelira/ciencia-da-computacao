package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.CanalEnvio;

public class NotificacaoCobranca extends Notificacao{
    private final double valor;

    public NotificacaoCobranca(CanalEnvio canal, double valor) {
        super(canal);
        this.valor = valor;
    }

    @Override
    protected String montarMensagem(String destinario) {
        return String.format("Fatura de R$ %.2f disponível para pagamento.", valor);
    }
}
