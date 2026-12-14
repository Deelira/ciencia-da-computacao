package SistemaDeNotificacao.Interface;

public interface CanalEnvio {
    void enviar(String destinatario, String mensagem);
    String getNome();
}
