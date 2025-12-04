package bolsa.vista;

import bolsa.modelo.Empresa;
import bolsa.modelo.Inversor;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class PanelInversor extends JPanel {
    private final JComboBox<String> comboEmpresas;
    private final JLabel lblCapital;
    private final Inversor inversor;
    private final List<Empresa> empresas;

    public PanelInversor(Inversor inversor, List<Empresa> empresas) {
        this.inversor = inversor;
        this.empresas = empresas;

        // === Configuración general ===
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false); // para el degradado
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 100), 2, true),
                "💰 Panel del Inversor",
                TitledBorder.CENTER, TitledBorder.TOP,
                new Font("Segoe UI Emoji", Font.BOLD, 15),
                Color.WHITE
        ));

        // === Etiqueta empresa ===
        JLabel lblEmpresa = new JLabel("🏛️ Empresa:");
        lblEmpresa.setForeground(Color.WHITE);
        lblEmpresa.setFont(new Font("Segoe UI Emoji", Font.BOLD, 13));
        lblEmpresa.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(lblEmpresa);

        // === ComboBox empresas ===
        comboEmpresas = new JComboBox<>();
        empresas.forEach(e -> comboEmpresas.addItem(e.getNombre()));
        comboEmpresas.setMaximumSize(new Dimension(180, 28));
        comboEmpresas.setBackground(new Color(35, 35, 60));
        comboEmpresas.setForeground(Color.WHITE);
        comboEmpresas.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        comboEmpresas.setFocusable(false);
        comboEmpresas.setBorder(BorderFactory.createLineBorder(new Color(70, 70, 100), 1, true));
        add(comboEmpresas);
        add(Box.createVerticalStrut(10));

        // === Capital ===
        lblCapital = new JLabel("💵 Capital: $" + String.format("%.2f", inversor.getCapital()));
        lblCapital.setForeground(Color.WHITE);
        lblCapital.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        lblCapital.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(lblCapital);
        add(Box.createVerticalStrut(20));

        // === Botones ===
        JButton btnComprar = crearBoton("✅ Comprar", new Color(39, 174, 96), new Color(33, 150, 83));
        JButton btnVender = crearBoton("❌ Vender", new Color(231, 76, 60), new Color(192, 57, 43));

        btnComprar.addActionListener(e -> {
            String nombre = (String) comboEmpresas.getSelectedItem();
            Empresa emp = empresas.stream().filter(x -> x.getNombre().equals(nombre)).findFirst().orElse(null);

            if (emp != null && inversor.comprar(nombre, emp.getPrecioAccion())) {
                lblCapital.setText("💵 Capital: $" + String.format("%.2f", inversor.getCapital()));
                JOptionPane.showMessageDialog(this,
                        "Compra exitosa de " + nombre + " 📈",
                        "Compra realizada", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Fondos insuficientes para comprar 📉",
                        "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnVender.addActionListener(e -> {
            String nombre = (String) comboEmpresas.getSelectedItem();
            Empresa emp = empresas.stream().filter(x -> x.getNombre().equals(nombre)).findFirst().orElse(null);

            if (emp != null && inversor.vender(nombre, emp.getPrecioAccion())) {
                lblCapital.setText("💵 Capital: $" + String.format("%.2f", inversor.getCapital()));
                JOptionPane.showMessageDialog(this,
                        "Venta realizada de " + nombre + " 📊",
                        "Venta realizada", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "No tienes acciones para vender ⚠️",
                        "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        add(btnComprar);
        add(Box.createVerticalStrut(8));
        add(btnVender);
    }

    private JButton crearBoton(String texto, Color base, Color hover) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 13));
        btn.setBackground(base);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 15, 6, 15));

        // 🎨 Efecto hover suave
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(base);
            }
        });
        return btn;
    }

    // 🌈 Fondo con degradado vertical
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(
                0, 0, new Color(30, 30, 55),
                0, getHeight(), new Color(10, 10, 25));
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }
}

