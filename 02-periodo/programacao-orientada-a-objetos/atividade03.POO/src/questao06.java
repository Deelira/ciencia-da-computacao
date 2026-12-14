import java.util.Scanner;

public class questao06 {


    public static void verificar_turno(char l_turno){
        if (l_turno == 'M'){
            System.out.println("Bom dia!");
        } else if (l_turno == 'T') {
            System.out.println("Boa tarde!");
        } else if (l_turno == 'N'){
            System.out.println("Boa noite!");
        } else {
            System.out.println("Valor inválido!");
        }
    }

    public static void main(String[] args) {
        Scanner letra_turno = new Scanner(System.in);
        System.out.print("Digite a letra correspondente ao seu turno (M - Manhã) (T - Tarde) (N - Noite): ");
        String turno = letra_turno.nextLine().toUpperCase();
        char l_turno = turno.charAt(0);

        verificar_turno(l_turno);
    }
}
