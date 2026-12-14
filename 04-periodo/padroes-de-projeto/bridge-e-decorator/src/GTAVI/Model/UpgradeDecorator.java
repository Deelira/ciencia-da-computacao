package GTAVI.Model;

import GTAVI.Interface.Arma;

public class UpgradeDecorator implements Arma {
    protected final Arma arma;

    protected UpgradeDecorator(Arma arma){
        this.arma = arma;
    }

    @Override
    public String getNome() {
        return arma.getNome();
    }

    @Override
    public int getDano() {
        return arma.getDano();
    }

    @Override
    public double getPrecisao() {
        return arma.getPrecisao();
    }

    @Override
    public int getCapacidade() {
        return arma.getCapacidade();
    }

    @Override
    public double getCadencia() {
        return arma.getCadencia();
    }

    @Override
    public boolean isSilenciosa() {
        return arma.isSilenciosa();
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao();
    }
}
