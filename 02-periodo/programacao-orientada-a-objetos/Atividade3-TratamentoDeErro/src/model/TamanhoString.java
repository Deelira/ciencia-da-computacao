package model;

import java.util.Scanner;

public class TamanhoString {

    public static void main(String[] args) {

        try {
            Scanner input = new Scanner(System.in);
            System.out.print("Digite o que desejar: ");
            String texto = input.nextLine();

            System.out.println(texto.length());

        } catch (NullPointerException e) {
            System.err.println("A string é nula!");
        }

    }
}
