import java.util.Scanner;

public class questao02 {

    public static void main(String[] args) {

        int [] numeros = {5, 15, 25, 35, 45};

        Scanner indice = new Scanner(System.in);

        System.out.print("Digite o índice desejado: ");

        int num = indice.nextInt();

        if (num >= 0 && num <= 4){
            System.out.printf("O valor correspondente é %d", numeros[num]);
        } else {
            System.out.println("Erro!\nDigite um índice entre 0 e 4.");
        }

    }
}
