import java.util.Scanner;

public class questao02 {


    public static void Positivo_Negativo(int num){

        if (num > 0){
            System.out.printf("O número %d é positivo!", num);
        } else {
            System.out.printf("O número %d é negativo!", num);
        }
    }

    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = numero.nextInt();

        Positivo_Negativo(num);
    }

}
