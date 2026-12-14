package exception;

public class DivisaoPorZero extends RuntimeException {
    public DivisaoPorZero() {
        super("Não é possível fazer divisão por zero.");
    }
}
