package GTAVI.Model;

import GTAVI.Interface.Arma;

public class Metralhadora implements Arma {
    @Override
    public String getNome() {
        return "Metralhadora";
    }

    @Override
    public int getDano() {
        return 15;
    }

    @Override
    public double getPrecisao() {
        return 0.55;
    }

    @Override
    public int getCapacidade() {
        return 100;
    }

    @Override
    public double getCadencia() {
        return 10.0;
    }

    @Override
    public boolean isSilenciosa() {
        return false;
    }

    @Override
    public String getDescricao() {
        return "Metralhadora pesada";
    }
}
