package bolsa.vista;

import bolsa.modelo.Empresa;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GraficoPanel extends JPanel {
    private final List<Empresa> empresas;

    public GraficoPanel(List<Empresa> empresas) {
        this.empresas = empresas;
        setPreferredSize(new Dimension(700, 180));
        setBackground(new Color(10, 10, 30));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = 80;
        for (Empresa e : empresas) {
            int altura = (int) e.getPrecioAccion();
            Color base = switch (e.getTendencia()) {
                case ALZA -> new Color(0, 255, 140);
                case BAJA -> new Color(255, 60, 80);
                default -> new Color(255, 230, 100);
            };

            GradientPaint gp = new GradientPaint(x, 0, base.darker(), x, 200, base.brighter());
            g2.setPaint(gp);

            // Sombra 3D
            g2.setColor(new Color(0, 0, 0, 80));
            g2.fillRoundRect(x + 5, 205 - altura / 2, 70, altura / 2, 20, 20);

            // Cuerpo de la barra
            g2.setPaint(gp);
            g2.fillRoundRect(x, 200 - altura / 2, 70, altura / 2, 20, 20);

            // Nombre debajo
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
            g2.drawString(e.getNombre(), x, 220);

            x += 200;
        }
    }
}

