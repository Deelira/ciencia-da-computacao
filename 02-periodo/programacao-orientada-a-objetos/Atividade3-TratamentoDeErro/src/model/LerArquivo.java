package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LerArquivo {

    public static void main(String[] args) {
        Scanner leitor = null;

        try {
            File arquivo = new File("dados.txt");
            leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()){
                String texto = leitor.nextLine();
                System.out.println(texto);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Arquivo não encontrado.");;
        } finally {
            if (leitor != null){
                leitor.close();
            }
            System.out.println("Fim da operação de leitura.");

        }

    }

}
