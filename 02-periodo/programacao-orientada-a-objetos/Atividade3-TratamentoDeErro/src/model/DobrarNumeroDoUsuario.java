package model;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DobrarNumeroDoUsuario {

    public static void main(String[] args) {

        try {

            int[] duplicados = new int[1];
            int contador = 0;

            Scanner input = new Scanner(System.in);
            System.out.print("Digite um número para ser duplicado: ");
            int num = input.nextInt();

            duplicados[contador] = num * 2;
            System.out.printf("O número %d duplicado é = %d\n", num, duplicados[0]);
            contador ++;

            System.out.print("Digite outro número: ");
            num = input.nextInt();

            duplicados[contador] = num;

        } catch (NumberFormatException e) {
            System.err.println("Não é possível converter o valor inteiro!");
        } catch (ArrayIndexOutOfBoundsException e){
            System.err.println("Índice inválido!");
        } catch (InputMismatchException e){
            System.err.println("Entrada inválida! Digite um número válido.");
        }

    }

}
