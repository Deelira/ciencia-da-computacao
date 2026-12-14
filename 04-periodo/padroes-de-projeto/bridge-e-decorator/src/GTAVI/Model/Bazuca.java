package GTAVI.Model;

import GTAVI.Interface.Arma;

public class Bazuca implements Arma {
    @Override
    public String getNome() {
        return "Bazuca";
    }

    @Override
    public int getDano() {
        return 500;
    }

    @Override
    public double getPrecisao() {
        return 0.40;
    }

    @Override
    public int getCapacidade() {
        return 1;
    }

    @Override
    public double getCadencia() {
        return 0.2;
    }

    @Override
    public boolean isSilenciosa() {
        return false;
    }

    @Override
    public String getDescricao() {
        return "Bazuca antitanque";
    }
}
