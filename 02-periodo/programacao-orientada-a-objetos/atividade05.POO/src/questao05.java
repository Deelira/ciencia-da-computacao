public class questao05 {

    public static void main(String[] args) {

        int[] numeros = {2, 5, 8, 10, 15, 18};

        int div;
        int contagem = 0;
        for (int i = 0; i < numeros.length; i++){
            div = numeros[i] % 2;

            if (div == 0){
                contagem ++;
            }
        }

        System.out.printf("Existem %d números pares.", contagem);

    }
}
