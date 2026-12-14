public class questao15 {

    public static void main(String[] args) {

        int num = 12;
        int resultado = num % 2;

        if (resultado == 0){
            System.out.printf("O número %d não é ímpar", num);
        } else {
            System.out.printf("O número %d é ímpar.", num);
        }
    }
}
