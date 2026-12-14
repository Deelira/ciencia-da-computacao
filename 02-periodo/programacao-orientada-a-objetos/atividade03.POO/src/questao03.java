import java.util.Scanner;

public class questao03 {

    public static void calcular_media(double[] notas){

        double soma = 0;
        for (int i = 0; i < notas.length; i++){
            soma += notas[i];
        }
        double media = soma / notas.length;

        if (media >= 7 && media < 10){
            System.out.println("Aprovado");
        } else if (media == 10) {
            System.out.println("Aprovado com distinção!");
        } else {
            System.out.println("Reprovado");
        }
    }

    public static void main(String[] args) {
        Scanner notas = new Scanner(System.in);
        double[] nota = new double[2];
        for (int i = 0; i < 2; i++){
            System.out.printf("Digite a %d nota: ", i+1);
            nota[i] = notas.nextDouble();
        }

        calcular_media(nota);
    }
}
