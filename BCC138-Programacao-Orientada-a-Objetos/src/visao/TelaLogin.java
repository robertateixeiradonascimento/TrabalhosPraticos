package visao;

import javax.swing.*;
import java.awt.*;
import controle.Loja;
import excecoes.AutenticacaoException;
import modelo.Administrador;
import modelo.Cliente;
import modelo.Usuario;

public class TelaLogin extends JFrame {
    private Loja loja;
    //configuracoes basicas
    private JTextField campoLogin;
    private JPasswordField campoSenha;
    private JButton botaoEntrar;
    private JButton botaoCadastrar;

    public TelaLogin(Loja loja) {
        this.loja = loja;
        setTitle("LOGIN - LOJA VIRTUAL");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(3, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        painel.add(new JLabel("Login: "));
        campoLogin = new JTextField();
        painel.add(campoLogin);

        painel.add(new JLabel("Senha: "));
        campoSenha = new JPasswordField();
        painel.add(campoSenha);

        botaoCadastrar = new JButton("Cadastrar-se");
        painel.add(botaoCadastrar);

        botaoEntrar = new JButton("Entrar");
        painel.add(botaoEntrar);

        add(painel);

        //aplicacao do botão Entrar
        botaoEntrar.addActionListener(e -> {
            String login = campoLogin.getText();
            String senha = new String(campoSenha.getPassword());

            try {
                Usuario u = loja.login(login, senha);

                if (u instanceof Administrador) {
                    new TelaAdministrador(loja).setVisible(true);
                    dispose();
                } else if (u instanceof Cliente) {
                    new TelaCliente(loja).setVisible(true);
                    dispose();
                }
            } catch (AutenticacaoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Login", JOptionPane.ERROR_MESSAGE);
            }
        });

        //aplicacao provisório do botão Cadastrar-se
       botaoCadastrar.addActionListener(e -> {
            new TelaCadastroCliente(loja).setVisible(true);
        });
    }
}