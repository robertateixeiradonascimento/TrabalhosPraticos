package visao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import controle.Loja;
import excecoes.AutenticacaoException;
import excecoes.DadosInvalidosException;
import modelo.Pedido;
import modelo.StatusPedido;
import modelo.Produto;
import modelo.ProdutoDigital;
import modelo.ProdutoFisico;

public class TelaAdministrador extends JFrame {
    private Loja loja;
    private DefaultTableModel modeloProdutos;
    private JTable tabelaProdutos;
    private DefaultTableModel modeloPedidos;
    private JTable tabelaPedidos;
    private JTextArea areaRelatorio;

    public TelaAdministrador(Loja loja) {
        this.loja = loja;

        //configurações da janela
        setTitle("Área do Administrador - Loja Virtual");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //barra superior (topo)
        JPanel topo = new JPanel(new BorderLayout());
        topo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel labelAdmin = new JLabel("Administrador: " + loja.getUsuarioAtual().getNomeCompleto());
        topo.add(labelAdmin, BorderLayout.WEST);

        JButton botaoSair = new JButton("Sair");
        topo.add(botaoSair, BorderLayout.EAST);

        botaoSair.addActionListener(e -> {
            loja.setUsuarioAtual(null);
            new TelaLogin(loja).setVisible(true);
            dispose();
        });

        add(topo, BorderLayout.NORTH);

        //painel de Abas
        JTabbedPane abas = new JTabbedPane();

        //gerenciar as abas
        JPanel painelProdutos = new JPanel(new BorderLayout());
        modeloProdutos = new DefaultTableModel(new String[]{"Código", "Nome", "Categoria", "Preço (R$)", "Estoque", "Tipo"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaProdutos = new JTable(modeloProdutos);
        painelProdutos.add(new JScrollPane(tabelaProdutos), BorderLayout.CENTER);

        JPanel botoesProdutos = new JPanel();
        JButton btnCadastrarProd = new JButton("Cadastrar Produto");
        JButton btnAlterarProd = new JButton("Alterar Produto");
        JButton btnRemoverProd = new JButton("Remover Produto");

        botoesProdutos.add(btnCadastrarProd);
        botoesProdutos.add(btnAlterarProd);
        botoesProdutos.add(btnRemoverProd);
        painelProdutos.add(botoesProdutos, BorderLayout.SOUTH);

        abas.addTab("Produtos", painelProdutos);

        //gerenciar pedidos
        JPanel painelPedidos = new JPanel(new BorderLayout());
        modeloPedidos = new DefaultTableModel(new String[]{"Nº", "Cliente", "Pagamento", "Status", "Total (R$)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaPedidos = new JTable(modeloPedidos);
        painelPedidos.add(new JScrollPane(tabelaPedidos), BorderLayout.CENTER);

        JPanel botoesPedidos = new JPanel();
        JButton btnStatusPedido = new JButton("Atualizar Status");
        JButton btnCancelarPedido = new JButton("Cancelar Pedido");

        botoesPedidos.add(btnStatusPedido);
        botoesPedidos.add(btnCancelarPedido);
        painelPedidos.add(botoesPedidos, BorderLayout.SOUTH);

        abas.addTab("Pedidos", painelPedidos);

        //fazer os relatorios
        JPanel painelRelatorios = new JPanel(new BorderLayout());
        areaRelatorio = new JTextArea();
        areaRelatorio.setEditable(false);
        areaRelatorio.setFont(new Font("Monospaced", Font.PLAIN, 13));
        painelRelatorios.add(new JScrollPane(areaRelatorio), BorderLayout.CENTER);

        JButton btnGerarRelatorio = new JButton("Atualizar Relatório");
        painelRelatorios.add(btnGerarRelatorio, BorderLayout.SOUTH);

        abas.addTab("Relatórios", painelRelatorios);

        add(abas, BorderLayout.CENTER);

        //aplicar as ações dos botões
        btnCadastrarProd.addActionListener(e -> {
            String[] opcoes = {"Produto Físico", "Produto Digital"};
            int tipo = JOptionPane.showOptionDialog(
                this,
                "Selecione o tipo de produto:",
                "Novo Produto",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
            );

            if (tipo == JOptionPane.CLOSED_OPTION) {
                return;
            }

            try {
                String codigoStr = JOptionPane.showInputDialog(this, "Código do produto (número inteiro):");
                if (codigoStr == null) return;
                int codigo = Integer.parseInt(codigoStr.trim());

                String nome = JOptionPane.showInputDialog(this, "Nome do produto:");
                if (nome == null) return;

                String descricao = JOptionPane.showInputDialog(this, "Descrição:");
                if (descricao == null) return;

                String categoria = JOptionPane.showInputDialog(this, "Categoria:");
                if (categoria == null) return;

                String precoStr = JOptionPane.showInputDialog(this, "Preço (R$):");
                if (precoStr == null) return;
                double preco = Double.parseDouble(precoStr.replace(",", ".").trim());

                Produto novoProduto;
                if (tipo == 0) {
                    String estoqueStr = JOptionPane.showInputDialog(this, "Quantidade em estoque:");
                    if (estoqueStr == null) return;
                    int estoque = Integer.parseInt(estoqueStr.trim());

                    String pesoStr = JOptionPane.showInputDialog(this, "Peso (em kg):");
                    if (pesoStr == null) return;
                    double peso = Double.parseDouble(pesoStr.replace(",", ".").trim());

                    novoProduto = new ProdutoFisico(codigo, nome, descricao, categoria, preco, estoque, peso);
                } else {
                    String tamanhoStr = JOptionPane.showInputDialog(this, "Tamanho do arquivo (em MB):");
                    if (tamanhoStr == null) return;
                    double tamanho = Double.parseDouble(tamanhoStr.replace(",", ".").trim());

                    String link = JOptionPane.showInputDialog(this, "Link para download:");
                    if (link == null) return;

                    // Confira se o construtor do seu ProdutoDigital recebe estoque ou define internamente
                    novoProduto = new ProdutoDigital(codigo, nome, descricao, categoria, preco, 999999, tamanho, link);
                }

                loja.cadastrarProduto(novoProduto);
                atualizarTabelaProdutos();
                gerarRelatorio();
                JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos para código, preço, estoque ou peso/tamanho.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (AutenticacaoException | DadosInvalidosException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao Cadastrar", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnAlterarProd.addActionListener(e -> {
            int linha = tabelaProdutos.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um produto na tabela para alterar.");
                return;
            }

            int codigo = (int) modeloProdutos.getValueAt(linha, 0);
            Produto atual = loja.buscarProduto(codigo);

            try {
                String novoNome = JOptionPane.showInputDialog(this, "Novo nome:", atual.getNome());
                if (novoNome == null) return;

                String novaDescricao = JOptionPane.showInputDialog(this, "Nova descrição:", atual.getDescricao());
                if (novaDescricao == null) return;

                String novaCategoria = JOptionPane.showInputDialog(this, "Nova categoria:", atual.getCategoria());
                if (novaCategoria == null) return;

                String novoPrecoStr = JOptionPane.showInputDialog(this, "Novo preço (R$):", atual.getPreco());
                if (novoPrecoStr == null) return;
                double novoPreco = Double.parseDouble(novoPrecoStr.replace(",", ".").trim());

            //produto digital tem estoque ilimitado, só o físico pergunta o estoque
            int novoEstoque = atual.getEstoque();
            if (atual instanceof ProdutoFisico) {
                String novoEstoqueStr = JOptionPane.showInputDialog(this, "Novo estoque:", atual.getEstoque());
                if (novoEstoqueStr == null) return;
                novoEstoque = Integer.parseInt(novoEstoqueStr.trim());
            }

        //atributos específicos de cada tipo, precisa fazer downcasting
        double novoPeso = 0.0;
        double novoTamanho = 0.0;
        String novoLink = null;
        if (atual instanceof ProdutoFisico) {
            double pesoAtual = ((ProdutoFisico) atual).getPeso();
            String pesoStr = JOptionPane.showInputDialog(this, "Novo peso (kg):", pesoAtual);
            if (pesoStr == null) return;
            novoPeso = Double.parseDouble(pesoStr.replace(",", ".").trim());
        } else if (atual instanceof ProdutoDigital) {
            ProdutoDigital digital = (ProdutoDigital) atual;
            String tamanhoStr = JOptionPane.showInputDialog(this, "Novo tamanho do arquivo (MB):", digital.getTamanho());
            if (tamanhoStr == null) return;
            novoTamanho = Double.parseDouble(tamanhoStr.replace(",", ".").trim());

            novoLink = JOptionPane.showInputDialog(this, "Novo link para download:", digital.getLink());
            if (novoLink == null) return;
        }

                //depois de coletar todos os dados, aplica as alterações
                loja.alterarProduto(codigo, novoNome, novaDescricao, novaCategoria, novoPreco, novoEstoque);
                if (atual instanceof ProdutoFisico) {
                    loja.alterarProdutoFisico(codigo, novoPeso);
                } else if (atual instanceof ProdutoDigital) {
                    loja.alterarProdutoDigital(codigo, novoTamanho, novoLink);
                }


                atualizarTabelaProdutos();
                gerarRelatorio();
                JOptionPane.showMessageDialog(this, "Produto alterado com sucesso!");
                            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Preço ou estoque inválido.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (AutenticacaoException | DadosInvalidosException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao Alterar", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRemoverProd.addActionListener(e -> {
            int linha = tabelaProdutos.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um produto na tabela para remover.");
                return;
            }

            int codigo = (int) modeloProdutos.getValueAt(linha, 0);
            int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja remover o produto código " + codigo + "?", "Confirmar Remoção", JOptionPane.YES_NO_OPTION);

            if (confirmacao == JOptionPane.YES_OPTION) {
                try {
                    loja.removerProduto(codigo);
                    atualizarTabelaProdutos();
                    gerarRelatorio();
                    JOptionPane.showMessageDialog(this, "Produto removido com sucesso!");
                } catch (AutenticacaoException | DadosInvalidosException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao Remover", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnStatusPedido.addActionListener(e -> {
            int linha = tabelaPedidos.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um pedido na tabela.");
                return;
            }

            Pedido pedido = loja.getPedidos().get(linha);
            StatusPedido novoStatus = (StatusPedido) JOptionPane.showInputDialog(
                this,
                "Selecione o novo status do pedido:",
                "Atualizar Status",
                JOptionPane.QUESTION_MESSAGE,
                null,
                StatusPedido.values(),
                pedido.getStatus()
            );

            if (novoStatus != null) {
                try {
                    loja.atualizarStatusPedido(pedido, novoStatus);
                    atualizarTabelaPedidos();
                    atualizarTabelaProdutos();
                    gerarRelatorio();
                    JOptionPane.showMessageDialog(this, "Status atualizado!");
                } catch (AutenticacaoException | DadosInvalidosException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCancelarPedido.addActionListener(e -> {
            int linha = tabelaPedidos.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um pedido para cancelar.");
                return;
            }

            Pedido pedido = loja.getPedidos().get(linha);
            int confirmacao = JOptionPane.showConfirmDialog(this, "Deseja cancelar este pedido e devolver os itens ao estoque?", "Cancelar Pedido", JOptionPane.YES_NO_OPTION);

            if (confirmacao == JOptionPane.YES_OPTION) {
                try {
                    loja.cancelarPedido(pedido);
                    atualizarTabelaPedidos();
                    atualizarTabelaProdutos();
                    gerarRelatorio();
                    JOptionPane.showMessageDialog(this, "Pedido cancelado e estoque atualizado!");
                } catch (AutenticacaoException | DadosInvalidosException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnGerarRelatorio.addActionListener(e -> gerarRelatorio());

        //carga inicial das tabelas e do relatório
        atualizarTabelaProdutos();
        atualizarTabelaPedidos();
        gerarRelatorio();
    }

    private void atualizarTabelaProdutos() {
        modeloProdutos.setRowCount(0);
        for (Produto p : loja.getProduto()) {
            String tipo = (p instanceof ProdutoFisico) ? "Físico" : "Digital";
            modeloProdutos.addRow(new Object[]{
                p.getCodigo(),
                p.getNome(),
                p.getCategoria(),
                String.format("%.2f", p.getPreco()),
                (p instanceof ProdutoDigital) ? "Ilimitado" : (Object) p.getEstoque(),
                tipo
            });
        }
    }

    private void atualizarTabelaPedidos() {
        modeloPedidos.setRowCount(0);
        for (int i = 0; i < loja.getPedidos().size(); i++) {
            Pedido p = loja.getPedidos().get(i);
            modeloPedidos.addRow(new Object[]{
                i + 1,
                p.getCliente().getNomeCompleto(),
                p.getFormaPagamento().getClass().getSimpleName(),
                p.getStatus(),
                String.format("%.2f", p.calcularValorTotal())
            });
        }
    }

    private void gerarRelatorio() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RELATÓRIO GERAL DA LOJA ===\n\n");

        double faturamentoTotal = 0.0;
        int aguardando = 0, confirmados = 0, finalizados = 0, cancelados = 0;

        for (Pedido p : loja.getPedidos()) {
            if (p.getStatus() != StatusPedido.CANCELADO) {
                faturamentoTotal += p.calcularValorTotal();
            }
            switch (p.getStatus()) {
                case AGUARDANDO_PAGAMENTO: aguardando++; break;
                case CONFIRMADO: confirmados++; break;
                case FINALIZADO: finalizados++; break;
                case CANCELADO: cancelados++; break;
            }
        }

        sb.append(String.format("Total de Pedidos Registrados: %d\n", loja.getPedidos().size()));
        sb.append(String.format(" - Aguardando Pagamento: %d\n", aguardando));
        sb.append(String.format(" - Confirmados: %d\n", confirmados));
        sb.append(String.format(" - Finalizados: %d\n", finalizados));
        sb.append(String.format(" - Cancelados: %d\n", cancelados));
        sb.append(String.format("\nFaturamento Total (pedidos ativos): R$ %.2f\n", faturamentoTotal));

        sb.append("\n=== PRODUTOS COM ESTOQUE BAIXO (<= 5 UNIDADES) ===\n");
        boolean algumBaixo = false;
        for (Produto p : loja.getProduto()) {
            if (p instanceof ProdutoFisico && p.getEstoque() <= 5) {
                sb.append(String.format(" - [%d] %s: %d unidade(s)\n", p.getCodigo(), p.getNome(), p.getEstoque()));
                algumBaixo = true;
            }
        }
        if (!algumBaixo) {
            sb.append("Nenhum produto físico com estoque crítico.\n");
        }

        areaRelatorio.setText(sb.toString());
    }
}