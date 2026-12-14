package br.com.cz.delivery.exceptions;

public class RecebimentoSalarioException extends RuntimeException {
    public RecebimentoSalarioException() {
        super("Não é possível recebe salário. Salário 0 ou negativo.");
    }
}
