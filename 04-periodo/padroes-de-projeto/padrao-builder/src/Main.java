public class Main {

    public static void main(String[] args) {


        ComputadorNormal pcNormal = new ComputadorNormal.BuilderNormal()
                .processador("Intel i5")
                .memoriaRam("16GB")
                .placaMae("B560M")
                .armazenamento("SSD 512GB")
                .build();

        System.out.println("--- COMPUTADOR NORMAL ---");
        System.out.println(pcNormal);


        ComputadorGamer pcGamer = new ComputadorGamer.BuilderGamer()
                .processador("Ryzen 7")
                .memoriaRam("32GB")
                .placaDeVideo("RTX 4060")
                .fonte("750W")
                .tecladoMecanico(true)
                .mouseDpi(16000)
                .waterCooler(true)
                .build();

        System.out.println("\n--- COMPUTADOR GAMER ---");
        System.out.println(pcGamer);


        System.out.println("\n--- TESTANDO DADOS DO GAMER ---");


        System.out.println("Processador: " + pcGamer.getProcessador());
        System.out.println("Placa de Vídeo: " + pcGamer.getPlacaDeVideo());


        System.out.println("Tem Water Cooler? " + pcGamer.isWaterCooler());
        System.out.println("Mouse DPI: " + pcGamer.getMouseDpi());

    }
}