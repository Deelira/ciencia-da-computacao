package GTAVI.Model;

import GTAVI.Interface.Arma;

public class Silenciador extends UpgradeDecorator{
    public Silenciador(Arma arma) {
        super(arma);
        if (arma instanceof Bazuca)
            throw new IllegalArgumentException(
                    "Silenciador incompatível com Bazuca!"
            );
    }

    @Override
    public String getNome() {
        return arma.getNome() + " + Silenciador";
    }

    @Override
    public int getDano() {
        return (int)(arma.getDano() * 0.9);
    }

    @Override
    public boolean isSilenciosa() {
        return true;
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "[silenciada]";
    }
}
