import java.util.Scanner;

public class questao19 {

    public static void main(String[] args) {

        Scanner notas = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        float nota1 = notas.nextFloat();

        System.out.print("Digite a segunda nota: ");
        float nota2 = notas.nextFloat();

        System.out.print("Digite a terceira nota: ");
        float nota3 = notas.nextFloat();

        System.out.print("Digite a quarta nota: ");
        float nota4 = notas.nextFloat();

        float media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.printf("A média final é %.2f", media);
    }
}
