package model;

import java.util.Scanner;

public class ConversaoStringInt {

    public static void main(String[] args) {

        try {
            Scanner input = new Scanner(System.in);
            System.out.print("Digite um número: ");
            String numero = input.nextLine();

            int num = Integer.parseInt(numero);

        } catch (NumberFormatException e) {
            System.err.println("Entrada inválida. Digite um número inteiro.");
        }

    }

}
