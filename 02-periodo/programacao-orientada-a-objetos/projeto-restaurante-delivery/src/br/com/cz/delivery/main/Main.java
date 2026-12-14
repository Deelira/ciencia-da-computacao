package br.com.cz.delivery.main;

import br.com.cz.delivery.enums.StatusEntregador;
import br.com.cz.delivery.model.restaurante.ItemCardapio;
import br.com.cz.delivery.model.restaurante.Restaurante;
import br.com.cz.delivery.model.usuario.Atendente;
import br.com.cz.delivery.model.usuario.Cliente;
import br.com.cz.delivery.model.usuario.Endereco;
import br.com.cz.delivery.model.usuario.Entregador;

import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws NoSuchAlgorithmException {

        System.out.println("=== Xique Shipp ===");


        Restaurante pizzariaDeelira = new Restaurante("Pizzaria do Deelira");
        System.out.printf("1. Restaurante criado: %s\n", pizzariaDeelira.getNome());


        Atendente atendente = new Atendente("Maria Silva", "12345678901", "maria@pizzaiola.com", "senha123");
        pizzariaDeelira.contratarAtendente(atendente);
        System.out.printf("2. Atendente contratado(a): %s\n", atendente.getNome());


        Entregador entregador1 = new Entregador("Keven Souza", "98765432100", "keven@entregador.com", "senha123");
        entregador1.alterarStatusEntregador(StatusEntregador.DISPONIVEL);
        pizzariaDeelira.contratarEntregador(entregador1);
        System.out.printf("3. Entregador contratado: %s\n", entregador1.getNome());


        Endereco endereco = new Endereco("123", "Rua das Almas", "Centro", "Cajazeiras", "58900-000", "Ap 101", "Próximo ao mercado");
        Cliente cliente = new Cliente("João da Silva", "11122233344", "joao@cliente.com", "senha123");
        System.out.printf("4. Cliente criado: %s \n", cliente.getNome());


        ItemCardapio pizzaCalabresa = new ItemCardapio("Pizza Calabresa", 5000);
        ItemCardapio refrigerante = new ItemCardapio("Refrigerante", 800);
        ItemCardapio sobremesa = new ItemCardapio("Sorvete", 1500);

        pizzariaDeelira.inserirNoCardapio(pizzaCalabresa);
        pizzariaDeelira.inserirNoCardapio(refrigerante);
        pizzariaDeelira.inserirNoCardapio(sobremesa);
        System.out.println("5. Itens adicionados ao cardápio");


        System.out.println("6. Itens no cardápio:");
        ArrayList<Object> itens = pizzariaDeelira.getCardapio().retornarTodos();
        for (int i = 0; i < itens.size(); i++) {
            ItemCardapio itemCardapio = (ItemCardapio) itens.get(i);
            System.out.println("   - " + itemCardapio.getNome() + " R$ " + (itemCardapio.getPreco() / 100.0));
        }


        ArrayList<ItemCardapio> itensPedido = new ArrayList<>();
        itensPedido.add(pizzaCalabresa);
        itensPedido.add(refrigerante);

        boolean pedidoFeito = pizzariaDeelira.fazerUmPedido(cliente, itensPedido);
        if (pedidoFeito){
            System.out.println("7. Pedido realizado com sucesso!");
        } else {
            System.out.println("7. Falha ao realizar pedido.");
        }

        int numeroPedidos = pizzariaDeelira.getPedidos().size();
        System.out.printf("8. Número de pedidos: %s" , numeroPedidos);


        Entregador entregadorDisponivel = pizzariaDeelira.enviarEntregador();
        System.out.printf("9. Entregador enviado: %s", entregadorDisponivel.getNome());

        atendente.receberSalario(30000);
        entregador1.receberSalario(10);
        System.out.println("10. Salários pagos:");
        System.out.println("   - Atendente: R$ " + atendente.getSaldo());
        System.out.println("   - Entregador: R$ " + entregador1.getSaldo());


        ArrayList<Object> itensEncontrados = pizzariaDeelira.getCardapio().buscarPorNome("Pizza");
        System.out.println("12. Busca por 'Pizza': " + itensEncontrados.size() + " itens encontrados");

        ItemCardapio itemPorId = (ItemCardapio) pizzariaDeelira.getCardapio().retornarPorId(1);
        System.out.println("13. Item com ID 1: " + (itemPorId != null ? itemPorId.getNome() : "Não encontrado"));

        boolean itemRemovido = pizzariaDeelira.getCardapio().removerPorId(2);
        System.out.println("14. Item removido (ID 2): " + (itemRemovido ? "Sucesso" : "Falha"));

        entregador1.alterarStatusEntregador(StatusEntregador.INDISPONIVEL);
        System.out.println("15. Status do entregador " + entregador1.getNome() + ": " + entregador1.getStatusEntregador());


    }
}