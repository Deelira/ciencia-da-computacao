package GTAVI.Model;

import GTAVI.Interface.Arma;

public class Mira extends UpgradeDecorator {
    public Mira(Arma arma) {
        super(arma);
        if (arma instanceof Bazuca)
            throw new IllegalArgumentException(
                    "Bazuca já possui sistema de mira balístico! 🚀");
    }
    @Override public String getNome()      {
        return arma.getNome() + " + Mira";
    }

    @Override public double getPrecisao()  {
        return Math.min(0.99, arma.getPrecisao() + 0.15);
    }

    @Override public String getDescricao() {
        return arma.getDescricao() + " [mira melhorada]";
    }
}