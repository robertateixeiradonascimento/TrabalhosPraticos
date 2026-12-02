import javax.swing.SwingUtilities;
import controle.Loja;
import visao.TelaLogin;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Loja loja = new Loja();
            TelaLogin telaLogin = new TelaLogin(loja);
            telaLogin.setVisible(true);
        });
    }
}