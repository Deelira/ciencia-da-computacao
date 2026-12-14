package GTAVI.Model;

import GTAVI.Interface.Arma;

public class CargaRapida extends UpgradeDecorator {
    public CargaRapida(Arma arma) {
        super(arma);
    }

    @Override public String getNome()    {
        return arma.getNome() + " + Carga Rápida";
    }

    @Override public double getCadencia(){
        return arma.getCadencia() * 1.25;
    }

    @Override public String getDescricao(){
        return arma.getDescricao() + " [recarga rápida]";
    }
}