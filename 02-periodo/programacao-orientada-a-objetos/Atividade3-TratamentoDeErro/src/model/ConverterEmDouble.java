package model;

import java.util.Scanner;

public class ConverterEmDouble {

    public static void main(String[] args) {
        boolean menu = true;

        while (menu){

            try {
                Scanner input = new Scanner(System.in);
                System.out.print("Digite um valor decimal a seguir: ");
                String numero= input.nextLine();

                double decimal = Double.parseDouble(numero);
                System.out.printf("O valor digitado é %.1f",decimal);
                menu = false;

            } catch (NumberFormatException e) {
                System.out.println("Formato inválido! Digite um número decimal (ex: 2.5 ou 10).");
            }
        }
    }
}
