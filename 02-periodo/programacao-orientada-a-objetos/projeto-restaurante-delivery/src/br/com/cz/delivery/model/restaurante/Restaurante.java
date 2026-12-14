package br.com.cz.delivery.model.restaurante;

import br.com.cz.delivery.enums.StatusEntregador;
import br.com.cz.delivery.model.usuario.Atendente;
import br.com.cz.delivery.model.usuario.Cliente;
import br.com.cz.delivery.model.usuario.Entregador;

import java.util.ArrayList;
import java.util.UUID;

public class Restaurante {
    private UUID id;
    private String nome;
    private ArrayList<Entregador> entregadores;
    private Atendente atendente;
    private ArrayList<Pedido> pedidos;
    private ArrayList<Entrega> entregas;
    private Cardapio cardapio;
    private ArrayList<Cliente> clientes;

    public Restaurante(String nome){
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.cardapio = new Cardapio();
        this.pedidos = new ArrayList<>();
        this.entregas = new ArrayList<>();
        this.entregadores = new ArrayList<>();
    }

    public boolean contratarAtendente(Atendente atendente){
        if (atendente == null){
            return false;
        }
        this.atendente = atendente;
        System.out.println("Atendente contratado com sucesso!");
        return true;
    }

    public boolean inserirNoCardapio(Object object){
        ItemCardapio item = (ItemCardapio) object;
        return this.cardapio.inserir(item);
    }

    public boolean contratarEntregador(Entregador entregador){
        if (entregador == null){
            return false;
        }
        System.out.println("Entregador contratado com sucesso!");
        return this.entregadores.add(entregador);
    }

    public boolean fazerUmPedido(Cliente comprador, ArrayList<ItemCardapio> itens){
        if (comprador == null || itens.isEmpty()){
            return false;
        }

        Pedido novoPedido = new Pedido(comprador, itens);
        System.out.printf("Pedido adicionado com sucesso! Código = $s", novoPedido.getCodigo());
        return this.pedidos.add(novoPedido);
    }

    public Pedido getPedidoId(String codigo){
        if (codigo == null){
            return null;
        }
        this.pedidos = getPedidos();
        for (int i = 0; i < pedidos.size(); i++){
            if (pedidos.get(i).getCodigo().equals(codigo)){
                System.out.printf("Pedido encontrado! %s", pedidos.get(i));
                return pedidos.get(i);
            }
        }
        return null;
    }

    public Cliente getClienteNome(String nome){
        if (nome == null){
            return null;
        }
        this.clientes = getClientes();
        for (int i = 0; i < clientes.size(); i++){
            if (clientes.get(i).getNome().equalsIgnoreCase(nome)){
                System.out.printf("Cliente encontrado! - %s", clientes.get(i).getNome());
                return clientes.get(i);
            }
        }
        return null;
    }

    public Cliente getClienteId(UUID id){
        if (id == null){
            return null;
        }
        this.clientes = getClientes();
        for (int i = 0; i < clientes.size(); i++){
            if (clientes.get(i).getId().equals(id)){
                System.out.printf("Cliente encontrado! - %s", clientes.get(i).getId().toString());
                return clientes.get(i);
            }
        }
        return null;
    }


    public Entrega getEntregaNomeCliente(String nome){
        if (nome == null){
            return null;
        }
        this.entregas = getEntregas();
        for (int i = 0; i < entregas.size(); i++){
            if (entregas.get(i).getCliente().getNome().equalsIgnoreCase(nome)){
                System.out.printf("Entrega encontrada! Pedido em nome de %s", entregas.get(i).getCliente().getNome());
                return entregas.get(i);
            }
        }
        return null;
    }

    public Entrega getEntregaNomeEntregador(String nome){
        if (nome == null){
            return null;
        }
        this.entregas = getEntregas();
        for (int i = 0; i < entregas.size(); i++){
            if (entregas.get(i).getEntregador().getNome().equalsIgnoreCase(nome)){
                System.out.printf("Entrega encontrada! Pedido emitido para o entregador %s", entregas.get(i).getEntregador().getNome());
                return entregas.get(i);
            }
        }
        return null;
    }


    public Entrega getEntregaCodigoPedido(String codigo) {
        if (codigo == null){
            return null;
        }
        this.entregas = getEntregas();
        for (int i = 0; i < entregas.size(); i ++){
            if (entregas.get(i).getPedido().getCodigo().equalsIgnoreCase(codigo)){
                System.out.printf("Entrega encontrada! Código do Pedido %s", entregas.get(i).getPedido().getCodigo());
                return entregas.get(i);
            }
        }
        return null;
    }

    public boolean setItemCardapio(Object obj){
        if (obj == null){
            return false;
        }
        return this.cardapio.inserir(obj);
    }


    public Entregador enviarEntregador(){
        this.entregadores = getEntregadores();
        if (entregadores == null || entregadores.isEmpty()){
            System.out.println("Nenhum entregador disponível!");
            return null;
        }
        ArrayList<Entregador> entregadoresDisponiveis = new ArrayList<>();
        for (int i = 0; i < entregadores.size(); i ++){
            if (entregadores.get(i).getStatusEntregador().equals(StatusEntregador.DISPONIVEL)){
                entregadoresDisponiveis.add(entregadores.get(i));
            }
        }
        if (!entregadoresDisponiveis.isEmpty()){
            Entregador entregador = entregadoresDisponiveis.get(0);
            entregador.alterarStatusEntregador(StatusEntregador.INDISPONIVEL);
            System.out.printf("Pedido enviado! Entregador = %s", entregador.getNome());
            return entregador;

        }
        System.out.println("Nenhum entregador disponível!");
        return null;
    }


    /**
     * Implemente métodos para:
     * - buscar pedido por id - ok
     * - buscar cliente por nome, id - ok - ok
     * - buscar entregas pelo nome do cliente, pelo nome do entregador e pelo codigo do pedido - ok - ok - ok
     * - cadastrar novo item no cardapio - ok
     * - enviar o entregador para entrega - ok
     * - e demais métodos que você achar fazer sentido existir no projeto, crie outros 8 métodos
    * */

    public ArrayList<Cliente> getClientes() { return clientes; }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Entrega> getEntregas() {
        return entregas;
    }

    public ArrayList<Entregador> getEntregadores() {
        return entregadores;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public Atendente getAtendente() {
        return atendente;
    }

    public Cardapio getCardapio() {
        return cardapio;
    }

    @Override
    public String toString() {
        return "Restaurante{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", entregadores=" + entregadores +
                ", atendente=" + atendente +
                ", pedidos=" + pedidos +
                ", entregas=" + entregas +
                ", cardapio=" + cardapio +
                '}';
    }
}
