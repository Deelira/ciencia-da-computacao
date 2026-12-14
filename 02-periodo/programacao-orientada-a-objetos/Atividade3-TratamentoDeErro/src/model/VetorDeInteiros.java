package model;


import java.util.InputMismatchException;
import java.util.Scanner;

public class VetorDeInteiros {

    static int[] numerosInteiros = new int[10];
    static int contador = 0;

    public static void main(String[] args) {

        try {

            Scanner listaNumeros = new Scanner(System.in);

            for (int i = 0; i < numerosInteiros.length; i++){

                System.out.print("Digite um número: ");
                int num = listaNumeros.nextInt();
                if (num == 0){
                    numerosInteiros[i] = num;
                    break;
                } else {
                    numerosInteiros[i] = num;
                    contador ++;
                }
            }

            for (int i = 0; i < contador; i++){
                System.out.println(numerosInteiros[i]);
            }

        } catch (ArrayIndexOutOfBoundsException e){
            System.err.println("Você informou mais de 10 valores");
        } catch (InputMismatchException e){
            System.err.println("Você informou um valor que não é numérico");
        }

    }

}
