package model;

import java.util.Scanner;

public class ArrayNull {
    public static void main(String[] args) {


        int indice = 0;
        String[] variados = {"José", null, "João"};

        int aux = 0;

        try {



            Scanner input = new Scanner(System.in);
            System.out.print("Digite o índice a ser verificado: ");
            indice = input.nextInt();

            String valor = variados[indice];
            System.out.printf("O tamanho da string %s é %d", variados[indice], variados[indice].length());


        } catch (NullPointerException e) {
            System.out.printf("A string na posição %d é nula!", indice);
        } catch (ArrayIndexOutOfBoundsException e){
            aux += 1;
            System.err.println(aux);
            System.err.println("Índice inválido!");
        } finally {
            System.out.println("FINALLY");
            for (int i = 0; i < variados.length; i++){
                System.out.println(variados[i]);
            }
        }
    }
}
