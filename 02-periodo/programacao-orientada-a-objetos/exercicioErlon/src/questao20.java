import java.util.Scanner;

public class questao20 {

    public static void main(String[] args) {

        Scanner dados = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora? ");
        double valor_horas = dados.nextDouble();

        System.out.print("Quantas horas você trabalhou no mês? ");
        double horas = dados.nextDouble();

        double receber = horas * valor_horas;
        double desconto_imposto = receber * 0.11;
        double desconto_inss = receber * 0.08;
        double desconto_sindicado = receber * 0.05;

        double resultado = receber - (desconto_imposto + desconto_inss + desconto_sindicado);

        System.out.printf("Salário bruto: R$ %.2f\n", receber);
        System.out.println("IR (11%): R$ " + desconto_imposto);
        System.out.println("INSS (8%): R$ " + desconto_inss);
        System.out.println("SINDICATO (5%): R$ " + desconto_sindicado);
        System.out.println("Salário Líquido: R$ " + resultado);


    }
}
