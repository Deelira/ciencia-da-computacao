public class PagamentoCartao implements Pagamento {

    @Override
    public void processarPagamento(double value) {
        double valorFinal = value + (value * 0.15);
        System.out.printf("Pagamento no valor de R$ %.2f efetuado com sucesso", valorFinal);
    }
}
