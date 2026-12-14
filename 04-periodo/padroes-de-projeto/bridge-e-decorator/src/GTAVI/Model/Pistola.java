package GTAVI.Model;

import GTAVI.Interface.Arma;

public class Pistola implements Arma {
    @Override
    public String getNome() {
        return "Pistola";
    }

    @Override
    public int getDano() {
        return 25;
    }

    @Override
    public double getPrecisao() {
        return 0.75;
    }

    @Override
    public int getCapacidade() {
        return 12;
    }

    @Override
    public double getCadencia() {
        return 2.0;
    }

    @Override
    public boolean isSilenciosa() {
        return false;
    }

    @Override
    public String getDescricao() {
        return "Pistola padrão";
    }
}
