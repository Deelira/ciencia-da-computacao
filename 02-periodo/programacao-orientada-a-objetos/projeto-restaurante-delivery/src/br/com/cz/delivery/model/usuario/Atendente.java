package br.com.cz.delivery.model.usuario;

import br.com.cz.delivery.contracts.IRecebedor;
import br.com.cz.delivery.exceptions.RecebimentoSalarioException;

import java.security.NoSuchAlgorithmException;

public class Atendente extends Usuario implements IRecebedor {

    private static final int VALOR_BONIFICACAO = 20_000;

    public Atendente(String nome, String doc, String email, String  senha) throws NoSuchAlgorithmException {
        super();
        this.setNome(nome);
        this.setDoc(doc);
        this.setEmail(email);
        this.setSenha(senha);
    }

    @Override
    public boolean receberSalario(int valor) {
        if (valor <= 0){
            throw new RecebimentoSalarioException();
        }
        this.moedas += valor;
        this.moedas += VALOR_BONIFICACAO;
        return true;
    }

    @Override
    public double getSaldo() {
        return (double) this.moedas /100;
    }

    @Override
    public String toString() {
        return "Atendente"+super.toString();
    }
}
