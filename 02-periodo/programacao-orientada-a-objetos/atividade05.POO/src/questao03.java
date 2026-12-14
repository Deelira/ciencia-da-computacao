public class questao03 {

    public static void main(String[] args) {

        int [] numeros = {3, 7, 1, 9, 12};

        int total = 0;

        for (int i = 0; i < numeros.length; i++){
            total = total + numeros[i];
        }

        System.out.printf("O total da soma é %d", total);

    }
}
