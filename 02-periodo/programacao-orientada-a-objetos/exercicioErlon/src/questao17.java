public class questao17 {

    public static void main(String[] args) {

        int num = 55;
        int mult = 5;
        int resultado = num % mult;

        if (resultado == 0){
            System.out.printf("O número %d é múltiplo de %d", num, mult);
        } else {
            System.out.printf("O número %d não é múltiplo de %d", num, mult);
        }
    }
}
