package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class LendoArquivoConfig {
    public static void main(String[] args) throws IOException {
        Scanner leitor = null;

        try {
            File arquivo = new File("config.txt");
            leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()){
                String texto = leitor.nextLine();
                System.out.println(texto);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado. Criando um novo...");;
            new File("config.txt").createNewFile();
            System.out.println("Arquivo criado com sucesso!");
        } finally {
            if (leitor != null){
                leitor.close();
            }
            System.out.println("Processo finalizado.");

        }

    }
}
