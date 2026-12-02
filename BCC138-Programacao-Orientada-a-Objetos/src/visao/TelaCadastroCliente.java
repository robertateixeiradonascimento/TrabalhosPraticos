package visao;

import javax.swing.*;
import java.awt.*;
import controle.Loja;
import excecoes.DadosInvalidosException;

public class TelaCadastroCliente extends JFrame{
    private Loja loja;
    private JTextField campoNome;
    private JTextField campoLogin;
    private JPasswordField campoSenha;
    private JTextField campoCpf;
    private JTextField campoEndereco;
    private JButton botaoSalvar;
    private JButton botaoCancelar;

    public TelaCadastroCliente(Loja loja){
        this.loja = loja;

        setTitle("CADASTRO CLIENTE");
        setSize(400,320);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(6, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        painel.add(new JLabel("Nome Completo: "));
        campoNome = new JTextField();
        painel.add(campoNome);

        painel.add(new JLabel("Login: "));
        campoLogin = new JTextField();
        painel.add(campoLogin);

        painel.add(new JLabel("Senha: "));
        campoSenha = new JPasswordField();
        painel.add(campoSenha);

        painel.add(new JLabel("CPF: "));
        campoCpf = new JTextField();
        painel.add(campoCpf);

        painel.add(new JLabel("Endereço: "));
        campoEndereco = new JTextField();
        painel.add(campoEndereco);

        botaoCancelar = new JButton("Cancelar");
        painel.add(botaoCancelar);

        botaoSalvar = new JButton("Salvar");
        painel.add(botaoSalvar);

        add(painel);

        botaoCancelar.addActionListener(e -> dispose());

        botaoSalvar.addActionListener(e ->{
            String nome, login, senha, cpf, endereco;
            nome = campoNome.getText();
            login = campoLogin.getText();
            senha = new String(campoSenha.getPassword());
            cpf = campoCpf.getText();
            endereco = campoEndereco.getText();

            try{
                loja.cadastrarCliente(nome, login, senha, cpf, endereco);
                JOptionPane.showMessageDialog(this, "Cliente Cadastrado!");
                dispose();
            } catch (DadosInvalidosException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro no Cadastro!", JOptionPane.ERROR_MESSAGE);
            }
        });

        



    }
}