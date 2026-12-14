package GTAVI.Model;

import GTAVI.Interface.Arma;

public class PenteEstendido extends UpgradeDecorator {
    public PenteEstendido(Arma arma) {
        super(arma);
        if (arma instanceof Bazuca)
            throw new IllegalArgumentException(
                    "Bazuca dispara um único foguete! 📦");
    }
    @Override public String getNome()      {
        return arma.getNome() + " + Pente Estendido";
    }

    @Override public int getCapacidade()   {
        return (int)(arma.getCapacidade() * 1.5);
    }

    @Override public String getDescricao() {
        return arma.getDescricao() + " [pente maior]";
    }
}