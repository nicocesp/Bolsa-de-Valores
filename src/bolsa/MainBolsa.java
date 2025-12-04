package bolsa;
import bolsa.vista.BolsaGUI;

public class MainBolsa {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new BolsaGUI().setVisible(true));
    }
}