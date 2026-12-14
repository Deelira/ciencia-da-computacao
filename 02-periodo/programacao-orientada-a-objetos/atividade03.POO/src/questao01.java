import java.util.Scanner;

public class questao01 {

    public static void maior_numero(int[] num){

        int maior = 0;
        for (int i = 0; i < num.length; i++){
            if (num[i] > maior){
                maior = num[i];
            }
        }

        System.out.printf("O maior número é %d", maior);
    }

    public static void main(String[] args) {

        Scanner numeros = new Scanner(System.in);
        int[] num = new int[2];
        for (int i = 0; i < 2; i++){
            System.out.printf("Digite o %dº número: ", i+1);
            num[i] = numeros.nextInt();
        }

        maior_numero(num);
    }
}
