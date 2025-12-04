package bolsa.vista;

import bolsa.controlador.SimuladorBolsa.SimuladorBolsa;
import bolsa.modelo.Inversor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BolsaGUI extends JFrame {
    private final SimuladorBolsa simulador;
    private final DefaultTableModel modeloTabla;
    private final GraficoLineal graficoLineal;

    public BolsaGUI() {
        simulador = new SimuladorBolsa();

        // === Fuentes compatibles con emojis ===
        UIManager.put("Label.font", new Font("Segoe UI Emoji", Font.PLAIN, 13));
        UIManager.put("Button.font", new Font("Segoe UI Emoji", Font.BOLD, 13));
        UIManager.put("TitledBorder.font", new Font("Segoe UI Emoji", Font.BOLD, 14));

        // === Configuración base ===
        setTitle("🏛️ Weiss Stock Simulator PRO – Visual Edition");
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(14, 22, 40));

        // === Tabla de empresas ===
        modeloTabla = new DefaultTableModel(new Object[]{"Empresa", "Precio", "Tendencia"}, 0);
        JTable tabla = new JTable(modeloTabla);
        tabla.setBackground(new Color(25, 30, 50));
        tabla.setForeground(Color.WHITE);
        tabla.setFont(new Font("Consolas", Font.PLAIN, 14));
        tabla.setRowHeight(26);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(new Color(46, 204, 113));
        tabla.getTableHeader().setForeground(Color.BLACK);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(new EmptyBorder(10, 10, 10, 10));

        // === Gráfico de precios ===
        graficoLineal = new GraficoLineal(simulador.getEmpresas());

        // === Inversor principal ===
        Inversor inversor = new Inversor("Heiner Weiss", 1500);

        // === Paneles derecho: Inversor + Estadísticas ===
        PanelInversor panelInv = new PanelInversor(inversor, simulador.getEmpresas());
        PanelEstadisticas panelEst = new PanelEstadisticas(inversor, simulador.getEmpresas());

        JPanel lateral = new JPanel(new GridLayout(2, 1, 5, 5));
        lateral.setBackground(new Color(10, 10, 25));
        lateral.setBorder(new EmptyBorder(5, 5, 5, 5));
        lateral.add(panelInv);
        lateral.add(panelEst);

        // === Botones superiores ===
        JButton btnStart = new JButton("▶️ Iniciar simulación");
        btnStart.setFont(new Font("Segoe UI Emoji", Font.BOLD, 15));
        btnStart.setBackground(new Color(46, 204, 113));
        btnStart.setForeground(Color.BLACK);
        btnStart.setFocusPainted(false);
        btnStart.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnStart.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JToggleButton btnModo = new JToggleButton("🌑 Modo noche");
        btnModo.setFont(new Font("Segoe UI Emoji", Font.BOLD, 15));
        btnModo.setBackground(new Color(52, 73, 94));
        btnModo.setForeground(Color.WHITE);
        btnModo.setFocusPainted(false);
        btnModo.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnModo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // === Barra superior ===
        JPanel barraSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        barraSuperior.setBackground(new Color(10, 15, 30));
        barraSuperior.add(btnStart);
        barraSuperior.add(btnModo);

        // === Listeners ===
        btnStart.addActionListener(e -> iniciarSimulacion());
        btnModo.addActionListener(e -> cambiarTema(btnModo.isSelected()));

        // === Estructura visual general ===
        add(barraSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(graficoLineal, BorderLayout.SOUTH);
        add(lateral, BorderLayout.EAST);
    }

    // === Métodos internos ===

    private void iniciarSimulacion() {
        simulador.iniciar();
        actualizarTabla();
        JOptionPane.showMessageDialog(this, "La simulación ha comenzado ▶️", "Simulación",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void actualizarTabla() {
        Timer timer = new Timer(1000, e -> {
            modeloTabla.setRowCount(0);
            simulador.getEmpresas().forEach(emp -> {
                String icono = switch (emp.getTendencia()) {
                    case ALZA -> "📈";
                    case BAJA -> "📉";
                    default -> "⏸️";
                };
                modeloTabla.addRow(new Object[]{
                        emp.getNombre(),
                        String.format("%.2f", emp.getPrecioAccion()),
                        icono
                });
            });
            graficoLineal.repaint();
        });
        timer.start();
    }

    private void cambiarTema(boolean noche) {
        Color fondo = noche ? new Color(14, 22, 40) : new Color(240, 240, 240);
        graficoLineal.setBackground(fondo);
        getContentPane().setBackground(fondo);

        JOptionPane.showMessageDialog(this,
                noche ? "🌑 Modo oscuro activado" : "☀️ Modo claro activado",
                "Cambio de tema",
                JOptionPane.INFORMATION_MESSAGE);
    }
}

