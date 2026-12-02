package controle;

import java.util.List;
import java.util.ArrayList;

import modelo.*;
import excecoes.*;

public class Loja {
    private List<Usuario> usuarios;
    private List<Produto> produtos;
    private List<Pedido> pedidos;
    private Usuario usuarioAtual;

    public Loja() {
        this.usuarios = new ArrayList<>();
        this.produtos = new ArrayList<>();
        this.pedidos  = new ArrayList<>();
        this.usuarioAtual = null;
        carregarDadosIniciais();
    }

    public void setUsuarioAtual(Usuario usuarioAtual) {
        this.usuarioAtual = usuarioAtual;
    }

    public List<Usuario> getUsuario() {
        return usuarios;
    }

    public List<Produto> getProduto() {
        return produtos;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public Usuario getUsuarioAtual() {
        return usuarioAtual;
    }

    private void carregarDadosIniciais() {
        try {
            // ---------- Usuários ----------
            Administrador administrador = new Administrador(1001, "Administrador Robs", "robs@gmail", "1227");
            Cliente c1 = new Cliente(110, "Roberta Linda", "roberta21@gmail", "1313", "112343", "Rua de brilhantes");
            Cliente c2 = new Cliente(1010, "Rope", "rpg@gmail", "0706", "121212", "Rua dos nerds");
            Cliente c3 = new Cliente(1011, "Ana Souza", "ana@gmail", "4321", "343434", "Rua das Flores, 45");
            this.usuarios.add(administrador);
            this.usuarios.add(c1);
            this.usuarios.add(c2);
            this.usuarios.add(c3);

            // ---------- Produtos físicos (código, nome, descrição, categoria, preço, estoque, peso em kg) ----------
            ProdutoFisico broche  = new ProdutoFisico(132, "Broche", "Azul e roxo", "Acessórios", 15.0, 100, 1);
            ProdutoFisico caneca  = new ProdutoFisico(133, "Caneca", "Caneca de cerâmica 300ml", "Casa", 35.0, 20, 0.4);
            ProdutoFisico fone    = new ProdutoFisico(134, "Fone de ouvido", "Fone com fio e microfone", "Eletrônicos", 120.0, 8, 0.3);
            ProdutoFisico mochila = new ProdutoFisico(135, "Mochila", "Mochila para notebook 15 polegadas", "Acessórios", 250.0, 6, 0.9);
            this.produtos.add(broche);
            this.produtos.add(caneca);
            this.produtos.add(fone);
            this.produtos.add(mochila);

            // ---------- Produtos digitais (código, nome, descrição, categoria, preço, estoque, tamanho em MB, link) ----------
            // Estoque 999999 é só um valor interno: o digital tem estoque ilimitado
            ProdutoDigital ebook  = new ProdutoDigital(201, "E-book", "A Hora da Estrela", "Livros", 28.90, 999999, 5.2, "https://loja.exemplo/ebook-filosofia");
            ProdutoDigital curso  = new ProdutoDigital(202, "Curso de POO", "Videoaulas de orientação a objetos", "Cursos", 199.90, 999999, 850.0, "https://loja.exemplo/curso-poo");
            ProdutoDigital papeis = new ProdutoDigital(203, "Pacote de wallpapers", "Imagens para Plano de tela", "Arte", 9.90, 999999, 120.5, "https://loja.exemplo/wallpapers");
            this.produtos.add(ebook);
            this.produtos.add(curso);
            this.produtos.add(papeis);

            // ---------- Pedidos já registrados (um de cada situação e forma de pagamento) ----------
            // 1) Pix, finalizado: 2 broches (com frete)
            c1.getCarrinho().adicionarItem(broche, 2);
            registrarPedidoInicial(c1, "pix", 0, StatusPedido.FINALIZADO);

            // 2) Cartão em 4x (com juros), finalizado: produtos digitais (sem frete)
            c1.getCarrinho().adicionarItem(ebook, 1);
            c1.getCarrinho().adicionarItem(curso, 1);
            registrarPedidoInicial(c1, "cartao", 4, StatusPedido.FINALIZADO);

            // 3) Cartão em 6x, confirmado: mochila + 2 canecas (subtotal >= 300, frete grátis)
            c2.getCarrinho().adicionarItem(mochila, 1);
            c2.getCarrinho().adicionarItem(caneca, 2);
            registrarPedidoInicial(c2, "cartao", 6, StatusPedido.CONFIRMADO);

            // 4) Boleto, aguardando pagamento
            c2.getCarrinho().adicionarItem(fone, 1);
            registrarPedidoInicial(c2, "boleto", 0, StatusPedido.AGUARDANDO_PAGAMENTO);

            // 5) Pix, cancelado (o estoque volta ao normal): produto físico + digital
            c3.getCarrinho().adicionarItem(caneca, 1);
            c3.getCarrinho().adicionarItem(papeis, 1);
            registrarPedidoInicial(c3, "pix", 0, StatusPedido.CANCELADO);
        } catch (Exception e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
        }
    }

    private void registrarPedidoInicial(Cliente cliente, String forma, int parcelas, StatusPedido status) throws Exception {
        Carrinho carrinho = cliente.getCarrinho();
        double base = carrinho.calcularSubTotal() + carrinho.calcularFreteTotal();

        Pagamento pagamento;
        if (forma.equals("pix")) {
            pagamento = new PagamentoPix(base);
        } else if (forma.equals("cartao")) {
            pagamento = new PagamentoCartao(base, parcelas);
        } else {
            pagamento = new PagamentoBoleto(base);
        }

        // Nasce sempre em AGUARDANDO_PAGAMENTO e reserva o estoque
        Pedido pedido = new Pedido(cliente, pagamento, carrinho.getItemCarrinho());
        pedido.finalizar();

        // Avança o estado passo a passo conforme o status inicial desejado
        if (status == StatusPedido.CONFIRMADO) {
            pedido.confirmarPagamento();
        } else if (status == StatusPedido.FINALIZADO) {
            pedido.confirmarPagamento();
            pedido.concluirEntrega();
        } else if (status == StatusPedido.CANCELADO) {
            pedido.cancelar();
        }

        this.pedidos.add(pedido);
        cliente.adicionarPedido(pedido);
        carrinho.limparCarrinho();
    }

    public Usuario login(String login, String senha) throws AutenticacaoException {
        if (login == null || senha == null || login.isBlank() || senha.isBlank()) {
            throw new AutenticacaoException("Preencha login e senha.");
        }
        for (Usuario u : this.usuarios) {
            if (u.autenticacao(login, senha)) {
                this.usuarioAtual = u;
                return u;
            }
        }
        throw new AutenticacaoException("Login ou senha inválidos.");
    }

    public void cadastrarCliente(String nomeCompleto, String login, String senha, String cpf, String endereco) throws DadosInvalidosException {
        if (nomeCompleto == null || login == null || senha == null ||
            cpf == null || endereco == null ||
            nomeCompleto.isBlank() || login.isBlank() ||
            senha.isBlank() || cpf.isBlank() || endereco.isBlank()) {
            throw new DadosInvalidosException("Todos os campos são obrigatórios.");
        }
        for (Usuario u : this.usuarios) {
            if (u.getLogin().equalsIgnoreCase(login)) {
                throw new DadosInvalidosException("Este login já está em uso.");
            }
            if (u instanceof Cliente) {
                Cliente c = (Cliente) u;
                if (c.getCpf().equals(cpf)) {
                    throw new DadosInvalidosException("CPF já cadastrado.");
                }
            }
        }

        int novoId = this.usuarios.size() + 1001;
        Cliente novoCliente = new Cliente(novoId, nomeCompleto, login, senha, cpf, endereco);
        this.usuarios.add(novoCliente);
    }

    public Produto buscarProduto(int codigo) {
        for (Produto p : this.produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public void cadastrarProduto(Produto produto) throws AutenticacaoException, DadosInvalidosException {
        if (!(this.usuarioAtual instanceof Administrador)) {
            throw new AutenticacaoException("Apenas administradores podem cadastrar produtos");
        }
        if (produto == null) {
            throw new DadosInvalidosException("Produto inválido.");
        }
        if (buscarProduto(produto.getCodigo()) != null) {
            throw new DadosInvalidosException("Produto já cadastrado.");
        }
        this.produtos.add(produto);
    }

    public void removerProduto(int codigo) throws AutenticacaoException, DadosInvalidosException {
        if (!(this.usuarioAtual instanceof Administrador)) {
            throw new AutenticacaoException("Apenas administradores podem remover produtos");
        }
        Produto p = buscarProduto(codigo);
        if (p == null) {
            throw new DadosInvalidosException("Produto não encontrado.");
        }
        this.produtos.remove(p);
    }

    public void alterarProduto(int codigo, String novoNome, String novaDescricao, String novaCategoria, double novoPreco, int novoEstoque) throws AutenticacaoException, DadosInvalidosException {
        if (!(this.usuarioAtual instanceof Administrador)) {
            throw new AutenticacaoException("Apenas administradores podem alterar produtos");
        }
        Produto p = buscarProduto(codigo);
        if (p == null) {
            throw new DadosInvalidosException("Produto não encontrado.");
        }
        if (novoNome == null || novoNome.isBlank() || novoPreco < 0.0 || novoEstoque < 0) {
            throw new DadosInvalidosException("Dados novos inválidos.");
        }
        p.setNome(novoNome);
        p.setDescricao(novaDescricao);
        p.setCategoria(novaCategoria);
        p.setPreco(novoPreco);
        p.setEstoque(novoEstoque);
    }

    public void alterarProdutoFisico(int codigo, double novoPeso) throws AutenticacaoException, DadosInvalidosException {
        if (!(this.usuarioAtual instanceof Administrador)) {
            throw new AutenticacaoException("Apenas administradores podem alterar produtos");
        }
        Produto p = buscarProduto(codigo);
        if (!(p instanceof ProdutoFisico)) {
            throw new DadosInvalidosException("O produto informado não é físico.");
        }
        if (novoPeso <= 0.0) {
            throw new DadosInvalidosException("Peso inválido.");
        }
        ProdutoFisico fisico = (ProdutoFisico) p; // downcasting
        fisico.setPeso(novoPeso);
    }

    public void alterarProdutoDigital(int codigo, double novoTamanho, String novoLink) throws AutenticacaoException, DadosInvalidosException {
        if (!(this.usuarioAtual instanceof Administrador)) {
            throw new AutenticacaoException("Apenas administradores podem alterar produtos");
        }
        Produto p = buscarProduto(codigo);
        if (!(p instanceof ProdutoDigital)) {
            throw new DadosInvalidosException("O produto informado não é digital.");
        }
        if (novoTamanho <= 0 || novoLink == null || novoLink.isBlank()) {
            throw new DadosInvalidosException("Tamanho ou link inválido.");
        }
        ProdutoDigital digital = (ProdutoDigital) p; // downcasting
        digital.setTamanho(novoTamanho);
        digital.setLink(novoLink);
    }

    public Pedido finalizarPedido(Pagamento pagamento) throws AutenticacaoException, DadosInvalidosException, EstoqueInsuficienteException {
        if (!(this.usuarioAtual instanceof Cliente)) {
            throw new AutenticacaoException("Apenas clientes podem finalizar pedidos");
        }
        Cliente cliente = (Cliente) this.usuarioAtual;
        if (cliente.getCarrinho().getItemCarrinho().isEmpty() || pagamento == null) {
            throw new DadosInvalidosException("Dados inválidos.");
        }

        try {
            Pedido novoPedido = new Pedido(
                cliente,
                pagamento,
                cliente.getCarrinho().getItemCarrinho()
            );
            novoPedido.finalizar(); // Verifica e baixa o estoque

            // Se não for boleto (Pix ou Cartão), o pagamento já é confirmado na hora
            if (!(pagamento instanceof PagamentoBoleto)) {
                novoPedido.confirmarPagamento();
            }

            this.pedidos.add(novoPedido);
            cliente.adicionarPedido(novoPedido);
            cliente.getCarrinho().limparCarrinho();
            return novoPedido;

        } catch (OperacaoInvalidaException | IllegalArgumentException e) {
            throw new DadosInvalidosException(e.getMessage());
        }
    }

    public Pedido buscarPedido(int posicao) throws DadosInvalidosException {
        if (posicao < 0 || posicao >= pedidos.size()) {
            throw new DadosInvalidosException("Pedido não encontrado.");
        }
        return pedidos.get(posicao);
    }

    public void atualizarStatusPedido(Pedido pedido, StatusPedido novoStatus) throws AutenticacaoException, DadosInvalidosException {
        if (!(this.usuarioAtual instanceof Administrador)) {
            throw new AutenticacaoException("Apenas administradores podem mudar o status do pedido.");
        }
        if (pedido == null || novoStatus == null) {
            throw new DadosInvalidosException("Dados inválidos.");
        }

        try {
            switch (novoStatus) {
                case CONFIRMADO:
                    pedido.confirmarPagamento();
                    break;
                case FINALIZADO:
                    pedido.concluirEntrega();
                    break;
                case CANCELADO:
                    cancelarPedido(pedido);
                    break;
                default:
                    throw new DadosInvalidosException("Transição de status inválida: " + novoStatus);
            }
        } catch (OperacaoInvalidaException e) {
            throw new DadosInvalidosException(e.getMessage());
        }
    }

    public void cancelarPedido(Pedido pedido) throws AutenticacaoException, DadosInvalidosException {
        if (this.usuarioAtual == null) {
            throw new AutenticacaoException("Usuário não autenticado.");
        }
        if (pedido == null) {
            throw new DadosInvalidosException("Pedido não encontrado.");
        }
        if (!(this.usuarioAtual instanceof Administrador) &&
            !(this.usuarioAtual.equals(pedido.getCliente()))) {
            throw new AutenticacaoException("Você não tem permissão para cancelar este pedido.");
        }

        try {
            pedido.cancelar(); // Já valida se está CANCELADO ou FINALIZADO e devolve o estoque se necessário
        } catch (OperacaoInvalidaException e) {
            throw new DadosInvalidosException(e.getMessage());
        }
    }
}