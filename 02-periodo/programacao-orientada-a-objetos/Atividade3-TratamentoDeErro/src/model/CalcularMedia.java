package model;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalcularMedia {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.print("Digite a primeira nota: ");
            double nota1 = input.nextDouble();
            System.out.print("Digite a segunda nota: ");
            double nota2 = input.nextDouble();
            System.out.print("Digite a terceira nota: ");
            double nota3 = input.nextDouble();

            if (nota1 < 0 || nota2 < 0 || nota3 < 0){
                throw new IllegalArgumentException();
            }

            double media = (nota1 + nota2 + nota3) / 3;
            System.out.printf("A sua média é %.2f\n", media);

        } catch (NumberFormatException e) {
            System.err.println("Erro: Valor inválido! Digite apenas números (ex: 7.5 ou 10).");
        } catch (IllegalArgumentException e){
            System.err.println("Nota inválida! As notas devem estar entre 0 e 10.");
        } catch (InputMismatchException e){
            System.err.println("Formato de nota inválido!");
        }
        finally {
            System.out.println("Fim do cálculo.");
        }


    }
}
