package biblioteca;

public class Main {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            biblioteca.TelaBiblioteca tela = new biblioteca.TelaBiblioteca();
            tela.setVisible(true);
        });
    }
}