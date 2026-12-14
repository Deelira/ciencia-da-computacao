import java.util.Scanner;

public class questao07 {

    public static void main(String[] args) {

        double[] notas_aluno = new double[5];

        Scanner notas = new Scanner(System.in);

        for (int i = 0; i < 5; i++){
            System.out.printf("Digite a %dª nota: ", (i+1));
            notas_aluno[i] = notas.nextDouble();
        }

        double soma = 0;

        for (int i = 0; i < notas_aluno.length; i++){
            soma = soma + notas_aluno[i];
        }

        double media = (soma / (notas_aluno.length));

        if (media >= 7 ){
            System.out.printf("Sua média é %.1f e você foi APROVADO!", media);
        }  else {
            System.out.printf("Sua média é %.1f e você foi REPROVADO!", media);
        }
    }
}
