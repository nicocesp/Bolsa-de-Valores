package bolsa.vista;

import bolsa.modelo.Empresa;
import bolsa.modelo.Inversor;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class PanelEstadisticas extends JPanel {
    private final JLabel lblTop, lblPromedio, lblEstado;
    private final Inversor inversor;
    private final List<Empresa> empresas;

    public PanelEstadisticas(Inversor inversor, List<Empresa> empresas) {
        this.inversor = inversor;
        this.empresas = empresas;

        // === Configuración base ===
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(20, 20, 40));
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 80), 2, true),
                "📊 Estadísticas en Vivo",
                TitledBorder.CENTER, TitledBorder.TOP,
                new Font("Segoe UI Emoji", Font.BOLD, 15),
                Color.WHITE));

        // === Etiquetas ===
        lblTop = crearEtiqueta("⭐ Top Empresa: -");
        lblPromedio = crearEtiqueta("📈 Promedio Mercado: -");
        lblEstado = crearEtiqueta("📉 Estado: Estable");

        add(Box.createVerticalStrut(10));
        add(lblTop);
        add(lblPromedio);
        add(lblEstado);

        // === Timer para actualizar cada segundo ===
        Timer timer = new Timer(1000, e -> actualizar());
        timer.start();
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        lbl.setBorder(new EmptyBorder(8, 10, 8, 10));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        return lbl;
    }

    private void actualizar() {
        if (empresas.isEmpty()) return;

        Empresa top = empresas.stream()
                .max((a, b) -> Double.compare(a.getPrecioAccion(), b.getPrecioAccion()))
                .orElse(null);

        double promedio = empresas.stream()
                .mapToDouble(Empresa::getPrecioAccion)
                .average().orElse(0);

        // Estado aleatorio (alza/baja)
        boolean alza = Math.random() > 0.5;

        lblTop.setText("⭐ Top Empresa: " +
                (top != null ? top.getNombre() + " $" + String.format("%.2f", top.getPrecioAccion()) : "-"));
        lblPromedio.setText("📈 Promedio Mercado: $" + String.format("%.2f", promedio));
        lblEstado.setText(alza ? "📈 Estado: Alza" : "📉 Estado: Baja");

        // 🎨 Cambio de color dinámico
        lblEstado.setForeground(alza ? new Color(46, 204, 113) : new Color(231, 76, 60));

        repaint();
    }

    // 🎨 Fondo degradado para darle más estética
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(
                0, 0, new Color(25, 25, 45),
                0, getHeight(), new Color(10, 10, 25));
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }
}
