import java.util.Scanner;

public class questao09 {

    public static void main(String[] args) {

        double[] numeros = new double[5];

        Scanner numero = new Scanner(System.in);

        for (int i = 0; i < numeros.length; i++){
            System.out.printf("Digite o %dº número: ", (i+1));
            numeros[i] = numero.nextDouble();
        }

        Scanner multiplicar = new Scanner(System.in);

        System.out.print("Por qual número você deseja multiplicar o vetor? ");
        double multiplicador = multiplicar.nextDouble();
        double[] resultado = new double[5];

        for (int i=0; i < numeros.length; i++){
              resultado[i] = numeros[i] * multiplicador;
        }

        for (int i=0; i < resultado.length; i++){
            System.out.printf("O resultado da multiplicação entre %.1f * %.1f é %.1f\n", numeros[i], multiplicador, resultado[i]);
        }

    }
}
