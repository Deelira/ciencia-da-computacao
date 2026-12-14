package model;

import exception.DivisaoPorZero;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Divisor {

    public static void main(String[] args) {

        Scanner numeros = new Scanner(System.in);

        try {

            System.out.print("Digite o primeiro número: ");
            int num1 = numeros.nextInt();
            System.out.print("Digite o segundo número: ");
            int num2 = numeros.nextInt();

            if (num2 == 0) {
                throw new DivisaoPorZero();
            }

            double resultado = (double) num1 / num2;
            System.out.printf("%d / %d = %.1f\n", num1 , num2, resultado);

        } catch (DivisaoPorZero e){
            System.err.println("Não é possível fazer divisão por zero!");

        } catch (InputMismatchException e){
            System.err.println("Valor informado não é numérico");

        }
    }


}
