import java.util.Scanner;

public class questao06 {

    public static void main(String[] args) {

        int[] numeros = {4, 8, 15, 16, 23, 42};

        Scanner num = new Scanner(System.in);
        System.out.print("Digite o número a verificar: ");
        int conferir = num.nextInt();

        String confere = null;

        for (int i = 0; i < numeros.length; i++){

            if (numeros[i] == conferir){
                confere = "encontrado";
            }
        }

        if (confere == "encontrado"){
            System.out.println("O número foi encontrado!");
        } else {
            System.out.println("O número não foi encontrado!");
        }

    }
}
