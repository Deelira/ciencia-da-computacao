import java.util.Scanner;

public class questao04 {

    public static void main(String[] args) {

        int [] numeros = new int[6];

        Scanner numero = new Scanner(System.in);

        for (int i = 0; i < 6; i++){
            System.out.printf("Digite o %dº número: ", (i+1));
            numeros[i] = numero.nextInt();
        }

        int maior = 0;
        int menor = 10000;

        for (int i = 0; i < 6; i++){

            if (numeros[i] > maior){
                maior = numeros[i];
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.printf("O maior número recebido é %d, e o menor é %d.", maior, menor);



    }
}
