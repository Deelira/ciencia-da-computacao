package GTAVI;

import GTAVI.Interface.Arma;
import GTAVI.Model.Bazuca;
import GTAVI.Model.CanoLongo;
import GTAVI.Model.CargaRapida;
import GTAVI.Model.Metralhadora;
import GTAVI.Model.Mira;
import GTAVI.Model.PenteEstendido;
import GTAVI.Model.Pistola;
import GTAVI.Model.Silenciador;

public class Main {

    public static void main(String[] args) {

        Arma pistolaSilenciada = new Silenciador(
                new Mira(
                        new PenteEstendido(new Pistola())));
        exibirStatusArma(pistolaSilenciada);

        Arma metralhadoraPesada = new CargaRapida(
                new CanoLongo(
                        new PenteEstendido(new Metralhadora())));
        exibirStatusArma(metralhadoraPesada);

        Arma bazucaRapida = new CargaRapida(new Bazuca());
        exibirStatusArma(bazucaRapida);

        Arma pistolaBasica = new Pistola();
        exibirStatusArma(pistolaBasica);

        Arma metralhadoraComMira = new Mira(new Metralhadora());
        exibirStatusArma(metralhadoraComMira);
    }

    private static void exibirStatusArma(Arma arma) {
        System.out.println("Nome: " + arma.getNome());
        System.out.println("Dano: " + arma.getDano());
        System.out.println("Precisao: " + (arma.getPrecisao() * 100) + "%");
        System.out.println("Capacidade: " + arma.getCapacidade());
        System.out.println("Cadencia: " + arma.getCadencia());
        System.out.println("Silenciosa: " + (arma.isSilenciosa() ? "Sim" : "Nao"));
        System.out.println("Descricao: " + arma.getDescricao());
        System.out.println();
    }
}