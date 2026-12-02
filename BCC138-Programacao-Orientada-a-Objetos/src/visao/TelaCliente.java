package visao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import controle.Loja;
import excecoes.AutenticacaoException;
import excecoes.DadosInvalidosException;
import excecoes.EstoqueInsuficienteException;
import excecoes.ParcelasInvalidasException;
import modelo.Cliente;
import modelo.ItemCarrinho;
import modelo.Pagamento;
import modelo.PagamentoBoleto;
import modelo.PagamentoCartao;
import modelo.PagamentoPix;
import modelo.Pedido;
import modelo.Produto;
import modelo.ProdutoDigital;
import modelo.ProdutoFisico;

public class TelaCliente extends JFrame {
    private Loja loja;
    private Cliente clienteLogado;

    // Componentes da Aba 1 (Catálogo)
    private DefaultTableModel modeloCatalogo;
    private JTable tabelaCatalogo;

    // Componentes da Aba 2 (Carrinho)
    private DefaultTableModel modeloCarrinho;
    private JTable tabelaCarrinho;
    private JLabel labelSubTotal;
    private JLabel labelFrete;
    private JLabel labelTotal;
    private JComboBox<String> comboPagamento;
    private JComboBox<Integer> comboParcelas;

    // Componentes da Aba 3 (Meus Pedidos)
    private DefaultTableModel modeloMeusPedidos;
    private JTable tabelaMeusPedidos;

    public TelaCliente(Loja loja) {
        this.loja = loja;
        this.clienteLogado = (Cliente) loja.getUsuarioAtual();

        // 1. Configurações básicas da janela
        setTitle("Área do Cliente - Loja Virtual");
        setSize(850, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 2. Barra superior (topo)
        JPanel topo = new JPanel(new BorderLayout());
        topo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel labelCliente = new JLabel("Bem-vindo(a), " + clienteLogado.getNomeCompleto());
        topo.add(labelCliente, BorderLayout.WEST);

        JButton botaoSair = new JButton("Sair");
        topo.add(botaoSair, BorderLayout.EAST);

        botaoSair.addActionListener(e -> {
            loja.setUsuarioAtual(null);
            new TelaLogin(loja).setVisible(true);
            dispose();
        });

        add(topo, BorderLayout.NORTH);

        // 3. Painel de Abas
        JTabbedPane abas = new JTabbedPane();

        // --- ABA 1: CATÁLOGO DE PRODUTOS ---
        JPanel painelCatalogo = new JPanel(new BorderLayout());
        modeloCatalogo = new DefaultTableModel(new String[]{"Código", "Nome", "Descrição", "Categoria", "Preço (R$)", "Estoque", "Detalhes"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaCatalogo = new JTable(modeloCatalogo);
        painelCatalogo.add(new JScrollPane(tabelaCatalogo), BorderLayout.CENTER);

        JPanel sulCatalogo = new JPanel();
        JButton btnAdicionarCarrinho = new JButton("Adicionar ao Carrinho");
        sulCatalogo.add(btnAdicionarCarrinho);
        painelCatalogo.add(sulCatalogo, BorderLayout.SOUTH);

        abas.addTab("Catálogo", painelCatalogo);

        // --- ABA 2: MEU CARRINHO ---
        JPanel painelCarrinho = new JPanel(new BorderLayout());
        modeloCarrinho = new DefaultTableModel(new String[]{"Código", "Produto", "Preço Unit. (R$)", "Qtd", "Subtotal (R$)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaCarrinho = new JTable(modeloCarrinho);
        painelCarrinho.add(new JScrollPane(tabelaCarrinho), BorderLayout.CENTER);

        JPanel sulCarrinho = new JPanel(new GridLayout(2, 1, 5, 5));
        sulCarrinho.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel painelValores = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        labelSubTotal = new JLabel("Subtotal: R$ 0,00");
        labelFrete = new JLabel("Frete: R$ 0,00");
        labelTotal = new JLabel("Total: R$ 0,00");
        comboPagamento = new JComboBox<>(new String[]{"Pix (5% desc.)", "Cartão de Crédito", "Boleto Bancário"});
        comboParcelas = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5, 6});
        comboParcelas.setEnabled(false);

        painelValores.add(labelSubTotal);
        painelValores.add(labelFrete);
        painelValores.add(new JLabel("Pagamento:"));
        painelValores.add(comboPagamento);
        painelValores.add(new JLabel("Parcelas:"));
        painelValores.add(comboParcelas);
        painelValores.add(labelTotal);

        JPanel painelBotoesCarrinho = new JPanel();
        JButton btnAlterarQtd = new JButton("Alterar Quantidade");
        JButton btnRemoverItem = new JButton("Remover Item");
        JButton btnFinalizar = new JButton("Finalizar Pedido");

        painelBotoesCarrinho.add(btnAlterarQtd);
        painelBotoesCarrinho.add(btnRemoverItem);
        painelBotoesCarrinho.add(btnFinalizar);

        sulCarrinho.add(painelValores);
        sulCarrinho.add(painelBotoesCarrinho);
        painelCarrinho.add(sulCarrinho, BorderLayout.SOUTH);

        abas.addTab("Carrinho", painelCarrinho);

        // --- ABA 3: MEUS PEDIDOS ---
        JPanel painelPedidos = new JPanel(new BorderLayout());
        modeloMeusPedidos = new DefaultTableModel(new String[]{"Nº", "Pagamento", "Status", "Total (R$)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaMeusPedidos = new JTable(modeloMeusPedidos);
        painelPedidos.add(new JScrollPane(tabelaMeusPedidos), BorderLayout.CENTER);

        JPanel sulPedidos = new JPanel();
        JButton btnVerResumo = new JButton("Ver Resumo");
        JButton btnCancelarPedido = new JButton("Cancelar Pedido");
        sulPedidos.add(btnVerResumo);
        sulPedidos.add(btnCancelarPedido);
        painelPedidos.add(sulPedidos, BorderLayout.SOUTH);

        abas.addTab("Meus Pedidos", painelPedidos);

        add(abas, BorderLayout.CENTER);

        // 4. Eventos dos botões e seletores
        btnAdicionarCarrinho.addActionListener(e -> {
            int linha = tabelaCatalogo.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um produto no catálogo.");
                return;
            }

            int codigo = (int) modeloCatalogo.getValueAt(linha, 0);
            Produto produto = loja.buscarProduto(codigo);

            String qtdStr = JOptionPane.showInputDialog(this, "Quantidade desejada:", "1");
            if (qtdStr == null) return;

            try {
                int qtd = Integer.parseInt(qtdStr.trim());
                if (qtd <= 0) {
                    JOptionPane.showMessageDialog(this, "A quantidade deve ser maior que zero.");
                    return;
                }
                clienteLogado.getCarrinho().adicionarItem(produto, qtd);
                atualizarTabelaCarrinho();
                JOptionPane.showMessageDialog(this, "Produto adicionado ao carrinho!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite um número inteiro válido.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (EstoqueInsuficienteException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Estoque Insuficiente", JOptionPane.ERROR_MESSAGE);
            }
        });

        comboPagamento.addActionListener(e -> {
            boolean isCartao = comboPagamento.getSelectedIndex() == 1;
            comboParcelas.setEnabled(isCartao);
            atualizarResumoValores();
        });

        comboParcelas.addActionListener(e -> atualizarResumoValores());

        btnAlterarQtd.addActionListener(e -> {
            int linha = tabelaCarrinho.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um item no carrinho.");
                return;
            }

            int codigo = (int) modeloCarrinho.getValueAt(linha, 0);
            String novaQtdStr = JOptionPane.showInputDialog(this, "Nova quantidade (0 para remover):");
            if (novaQtdStr == null) return;

            try {
                int novaQtd = Integer.parseInt(novaQtdStr.trim());
                clienteLogado.getCarrinho().alterarQuantidade(codigo, novaQtd);
                atualizarTabelaCarrinho();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite um número inteiro válido.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (EstoqueInsuficienteException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Estoque Insuficiente", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRemoverItem.addActionListener(e -> {
            int linha = tabelaCarrinho.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um item no carrinho para remover.");
                return;
            }

            int codigo = (int) modeloCarrinho.getValueAt(linha, 0);
            clienteLogado.getCarrinho().removerItem(codigo);
            atualizarTabelaCarrinho();
        });

        btnFinalizar.addActionListener(e -> {
         Pagamento formaPagamento;
         int opcao = comboPagamento.getSelectedIndex();

         double valorBase = clienteLogado.getCarrinho().calcularSubTotal()
                     + clienteLogado.getCarrinho().calcularFreteTotal();

         try {
           if (opcao == 0) {
            formaPagamento = new PagamentoPix(valorBase);
           } else if (opcao == 1) {
            int parcelas = (int) comboParcelas.getSelectedItem();
            formaPagamento = new PagamentoCartao(valorBase, parcelas);
           } else {
            formaPagamento = new PagamentoBoleto(valorBase);
          }
         } catch (ParcelasInvalidasException ex) {
           JOptionPane.showMessageDialog(this, ex.getMessage(), "Parcelas inválidas", JOptionPane.ERROR_MESSAGE);
           return;
         }

         try {
          Pedido pedido = loja.finalizarPedido(formaPagamento);
          atualizarTabelaCatalogo();
          atualizarTabelaCarrinho();
          atualizarTabelaMeusPedidos();

          JOptionPane.showMessageDialog(this, pedido.gerarResumo(), "Pedido Finalizado!", JOptionPane.INFORMATION_MESSAGE);
         } catch (AutenticacaoException | DadosInvalidosException | EstoqueInsuficienteException ex) {
           JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao Finalizar Pedido", JOptionPane.ERROR_MESSAGE);
         }
       });

        btnVerResumo.addActionListener(e -> {
            int linha = tabelaMeusPedidos.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um pedido na tabela.");
                return;
            }

            Pedido pedido = clienteLogado.getPedidos().get(linha);
            JOptionPane.showMessageDialog(this, pedido.gerarResumo(), "Resumo do Pedido", JOptionPane.INFORMATION_MESSAGE);
        });

        btnCancelarPedido.addActionListener(e -> {
            int linha = tabelaMeusPedidos.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um pedido para cancelar.");
                return;
            }

            Pedido pedido = clienteLogado.getPedidos().get(linha);
            int confirmacao = JOptionPane.showConfirmDialog(this, "Deseja realmente cancelar este pedido?", "Cancelar Pedido", JOptionPane.YES_NO_OPTION);

            if (confirmacao == JOptionPane.YES_OPTION) {
                try {
                    loja.cancelarPedido(pedido);
                    atualizarTabelaMeusPedidos();
                    atualizarTabelaCatalogo();
                    JOptionPane.showMessageDialog(this, "Pedido cancelado com sucesso!");
                } catch (AutenticacaoException | DadosInvalidosException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao Cancelar", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 5. Carga inicial das tabelas
        atualizarTabelaCatalogo();
        atualizarTabelaCarrinho();
        atualizarTabelaMeusPedidos();
    }

    private void atualizarTabelaCatalogo() {
        String especifico;
        modeloCatalogo.setRowCount(0);
        for(Produto p : loja.getProduto()){
            if(p instanceof ProdutoFisico){
                double peso = ((ProdutoFisico) p).getPeso();
                especifico = "Peso: " + peso + " KG";
            }
            else{
                especifico  = "Tamanho: " + ((ProdutoDigital) p).getTamanho() + " MB";
            }
            modeloCatalogo.addRow(new Object[]{
                p.getCodigo(),
                p.getNome(),
                p.getDescricao(),
                p.getCategoria(),
                String.format("%.2f", p.getPreco()),
                (p instanceof ProdutoDigital) ? "Ilimitado" : (Object) p.getEstoque(),
                especifico
            });
        }
    }

    private void atualizarTabelaCarrinho() {
       modeloCarrinho.setRowCount(0);
       for(ItemCarrinho item : clienteLogado.getCarrinho().getItemCarrinho()){
          Produto p = item.getProduto();
          double subTotalItem = p.getPreco() * item.getQuantidade();

          modeloCarrinho.addRow(new Object[]{
            p.getCodigo(),
            p.getNome(),
            String.format("%.2f", p.getPreco()),
            item.getQuantidade(),
            String.format("%.2f", subTotalItem)
          });
       }
       atualizarResumoValores();
    }

    private void atualizarResumoValores() {
    double sub = clienteLogado.getCarrinho().calcularSubTotal();
    if (sub == 0.0) {
        labelSubTotal.setText("Subtotal: R$ 0,00");
        labelFrete.setText("Frete: R$ 0,00");
        labelTotal.setText("Total: R$ 0,00");
        return;
    }

    double frete = clienteLogado.getCarrinho().calcularFreteTotal();
    double base = sub + frete;

    Pagamento pag;
    int opcao = comboPagamento.getSelectedIndex();
    try {
        if (opcao == 0) {
            pag = new PagamentoPix(base);
        } else if (opcao == 1) {
            int parcelas = (int) comboParcelas.getSelectedItem();
            pag = new PagamentoCartao(base, parcelas);
        } else {
            pag = new PagamentoBoleto(base);
        }
    } catch (ParcelasInvalidasException ex) {
        return;
    }

    double totalFinal = pag.calcularTotal();

    labelSubTotal.setText(String.format("Subtotal: R$ %.2f", sub));
    labelFrete.setText(String.format("Frete: R$ %.2f", frete));
    String textoTotal = String.format("Total: R$ %.2f", totalFinal);
    if (pag instanceof PagamentoCartao) { // downcasting para acessar as parcelas
      PagamentoCartao cartao = (PagamentoCartao) pag;
      textoTotal += String.format(" (%dx de R$ %.2f)", cartao.getQuantidade(), cartao.getValorParcela());
    }
    labelTotal.setText(textoTotal);
   }

   private void atualizarTabelaMeusPedidos() {
        modeloMeusPedidos.setRowCount(0);
        for (int i = 0; i < clienteLogado.getPedidos().size(); i++) {
            Pedido p = clienteLogado.getPedidos().get(i);
            modeloMeusPedidos.addRow(new Object[]{
                i + 1,
                p.getFormaPagamento().getClass().getSimpleName(),
                p.getStatus(),
                String.format("%.2f", p.calcularValorTotal())
            });
        }
    }
}