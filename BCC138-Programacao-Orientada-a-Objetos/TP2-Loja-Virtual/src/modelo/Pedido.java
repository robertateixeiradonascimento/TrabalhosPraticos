package modelo;

import java.util.List;
import java.util.ArrayList;
import excecoes.EstoqueInsuficienteException;
import excecoes.OperacaoInvalidaException;

public class Pedido {
    private Cliente cliente;
    private Pagamento formaPagamento;
    private StatusPedido status;
    private List<ItemCarrinho> compra;
    private boolean estoqueBaixado;
    //Construtor inicializa o pedido com status inicial e cria uma cópia da lista de compras
    public Pedido(Cliente cliente, Pagamento formaPagamento, List<ItemCarrinho> compra) {
        if (compra == null || compra.isEmpty()) {
            throw new IllegalArgumentException("O pedido não pode ser criado vazio.");
        }
        this.cliente = cliente;
        this.formaPagamento = formaPagamento;
        this.status = StatusPedido.AGUARDANDO_PAGAMENTO;
        this.compra = new ArrayList<>(compra);
        this.estoqueBaixado = false;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Pagamento getFormaPagamento() {
        return formaPagamento;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public boolean isEstoqueBaixado() {
        return estoqueBaixado;
    }

    public List<ItemCarrinho> getCompra() {
        return new ArrayList<>(compra);
    }
    //permite alterar a forma de pagamento apenas enquanto o pedido nao for confirmado/finalizado
    public void setFormaPagamento(Pagamento formaPagamento) throws OperacaoInvalidaException {
        if (this.status != StatusPedido.AGUARDANDO_PAGAMENTO) {
            throw new OperacaoInvalidaException("Não é possível alterar o pagamento após a conclusão.");
        }
        this.formaPagamento = formaPagamento;
    }
    //verifica a disponibilidade de todos os itens antes de finalizar e retirar do estoque
    public void finalizar() throws EstoqueInsuficienteException, OperacaoInvalidaException {
        if (status != StatusPedido.AGUARDANDO_PAGAMENTO || estoqueBaixado) {
            throw new OperacaoInvalidaException("Pedido já finalizado ou inválido para finalização.");
        }

        for (ItemCarrinho item : compra) {
            if (!item.getProduto().temEstoqueDisponivel(item.getQuantidade())) {
                throw new EstoqueInsuficienteException(
                    "Estoque insuficiente para o produto: " + item.getProduto().getNome()
                );
            }
        }

        for (ItemCarrinho item : compra) {
            item.getProduto().reduzirEstoque(item.getQuantidade());
        }
        this.estoqueBaixado = true;
    }
    //avanca o status do pedido para CONFIRMADO apos o estoque ter sido reservado
    public void confirmarPagamento() throws OperacaoInvalidaException {
        if (status != StatusPedido.AGUARDANDO_PAGAMENTO || !estoqueBaixado) {
            throw new OperacaoInvalidaException("O pedido precisa estar finalizado e aguardando pagamento.");
        }
        this.status = StatusPedido.CONFIRMADO;
    }
    //conclui o ciclo do pedido apos o pagamento ser confirmado
    public void concluirEntrega() throws OperacaoInvalidaException {
        if (status != StatusPedido.CONFIRMADO) {
            throw new OperacaoInvalidaException("Só é possível finalizar pedidos já confirmados.");
        }
        this.status = StatusPedido.FINALIZADO;
    }
    //cancela o pedido se ele ainda nao foi finalizado e devolve o estoque
    public void cancelar() throws OperacaoInvalidaException {
        if (status == StatusPedido.CANCELADO) {
            throw new OperacaoInvalidaException("O pedido já está cancelado.");
        }
        if (status == StatusPedido.FINALIZADO) {
            throw new OperacaoInvalidaException("Pedido finalizado não pode ser cancelado.");
        }
        if (estoqueBaixado) {
            for (ItemCarrinho item : compra) {
                item.getProduto().reporEstoque(item.getQuantidade());
            }
            this.estoqueBaixado = false;
        }
        this.status = StatusPedido.CANCELADO;
    }

    public double calcularSubTotal() {
        return Carrinho.somarSubTotal(compra);
    }

    public double calcularFrete() {
        return Carrinho.somarFrete(compra);
    }
    //calcula o valor final, aplicando as regras do pagamento escolhido
    public double calcularValorTotal() {
        if (formaPagamento != null) {
            return formaPagamento.calcularTotal();
        }
        return calcularSubTotal() + calcularFrete();
    }
    //monta os detalhes do pedido
    public String gerarResumo() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RESUMO DO PEDIDO ===\n");
        sb.append("Cliente: ").append(cliente.getNomeCompleto()).append("\n");
        sb.append("Status: ").append(status).append("\n");
        String textoPagamento = "Não definido";
        if (formaPagamento != null) {
            textoPagamento = formaPagamento.getClass().getSimpleName();
            if (formaPagamento instanceof PagamentoCartao) { // downcasting
                PagamentoCartao cartao = (PagamentoCartao) formaPagamento;
                textoPagamento += String.format(" (%dx de R$ %.2f)", cartao.getQuantidade(), cartao.getValorParcela());
            }
        }
        sb.append("Pagamento: ").append(textoPagamento).append("\n\n");
        sb.append("Itens:\n");

        for (ItemCarrinho item : compra) {
            Produto p = item.getProduto();
            double subItem = p.getPreco() * item.getQuantidade();
            sb.append(String.format(" - %s (x%d): R$ %.2f", p.getNome(), item.getQuantidade(), subItem));

            if (p instanceof ProdutoDigital) {
                sb.append(" [Link: ").append(((ProdutoDigital) p).getLink()).append("]");
            }
            sb.append("\n");
        }

        sb.append(String.format("\nSubtotal: R$ %.2f\n", calcularSubTotal()));
        sb.append(String.format("Frete: R$ %.2f\n", calcularFrete()));
        sb.append(String.format("Total Final: R$ %.2f\n", calcularValorTotal()));

        return sb.toString();
    }
}