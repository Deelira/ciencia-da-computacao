public class PagamentoPix implements Pagamento{


    @Override
    public void processarPagamento(double value) {
        System.out.printf("Pagamento no valor de R$ %.2f efetuado com sucesso", value);
    }
}
