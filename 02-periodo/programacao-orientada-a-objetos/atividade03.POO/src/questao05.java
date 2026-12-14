import java.util.Scanner;

public class questao05 {

    public static void Maior_e_menor(int[] num){
        int maior = 0;
        for (int i = 0; i < num.length; i++){
            if (num[i] > maior){
                maior = num[i];
            }
        }
        int menor = 100000;
        for (int i = 0; i < num.length; i++){
            if (num[i] < menor){
                menor = num[i];
            }
        }

        System.out.printf("O maior número é %d\n", maior);
        System.out.printf("O menor número é %d", menor);
    }

    public static void main(String[] args) {
        Scanner numeros = new Scanner(System.in);
        int[] num = new int[3];
        for (int i = 0; i < 3; i++){
            System.out.printf("Digite o %dº número: ", i + 1);
            num[i] = numeros.nextInt();
        }
        Maior_e_menor(num);

    }
}
