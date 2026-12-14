package GTAVI.Model;

import GTAVI.Interface.Arma;

public class CanoLongo extends UpgradeDecorator {
    public CanoLongo(Arma arma) {
        super(arma);
        if (arma instanceof Bazuca)
            throw new IllegalArgumentException("Bazuca já é um cano gigante! 🚀");
    }

    @Override public String getNome()      {
        return arma.getNome() + " + Cano Longo";
    }

    @Override public int getDano()         {
        return (int)(arma.getDano() * 1.10);
    }

    @Override public double getPrecisao()  {
        return Math.min(0.99, arma.getPrecisao() + 0.05);
    }

    @Override public String getDescricao() {
        return arma.getDescricao() + " [cano alongado]";
    }
}