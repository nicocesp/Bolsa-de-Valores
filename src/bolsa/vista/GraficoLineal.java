package bolsa.vista;

import bolsa.modelo.*;
import javax.swing.*;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Panel que dibuja un gráfico de líneas dinámico
 * mostrando el historial de precios de las empresas.
 */
public class GraficoLineal extends JPanel {

    private final List<Empresa> empresas;
    private final Map<String, List<Double>> historial = new HashMap<>();

    public GraficoLineal(List<Empresa> empresas) {
        this.empresas = empresas;

        setPreferredSize(new Dimension(700, 200));
        setBackground(new Color(10, 10, 30));

        // Inicializa el historial vacío
        for (Empresa e : empresas) {
            historial.put(e.getNombre(), new ArrayList<>());
        }

        // Actualiza el historial cada segundo
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
            for (Empresa emp : empresas) {
                historial.get(emp.getNombre()).add(emp.getPrecioAccion());
                // Limita el historial a 60 puntos
                if (historial.get(emp.getNombre()).size() > 60) {
                    historial.get(emp.getNombre()).remove(0);
                }
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        g2.setColor(Color.WHITE);
        g2.drawString("📈 Historial de precios", 20, 20);

        int index = 0;
        for (Empresa emp : empresas) {
            List<Double> datos = historial.get(emp.getNombre());
            if (datos.size() < 2) continue;

            // 🎨 Colores por tipo de empresa
            Color color = getColorPorEmpresa(emp);
            g2.setColor(color);

            for (int i = 1; i < datos.size(); i++) {
                int x1 = (i - 1) * (width / 60);
                int x2 = i * (width / 60);
                int y1 = height - (int) (datos.get(i - 1) * 2);
                int y2 = height - (int) (datos.get(i) * 2);

                // Líneas suaves
                g2.drawLine(x1, y1, x2, y2);
            }

            // 🏷️ Etiqueta de color
            g2.setColor(color);
            g2.drawString(emp.getNombre(), 20 + index * 140, height - 10);
            index++;
        }
    }

    /**
     * Devuelve un color único según el tipo de empresa
     */
    private Color getColorPorEmpresa(Empresa e) {
        if (e instanceof EmpresaTech) return new Color(0, 255, 180);          // verde menta
        if (e instanceof EmpresaEnergia) return new Color(255, 215, 0);       // dorado
        if (e instanceof EmpresaFinanciera) return new Color(255, 100, 100);  // rojo coral
        if (e instanceof EmpresaAuto) return new Color(255, 140, 0);          // naranja
        if (e instanceof EmpresaFarma) return new Color(170, 100, 255);       // lila
        if (e instanceof EmpresaTelecom) return new Color(0, 180, 255);       // celeste
        if (e instanceof EmpresaAlimentos) return new Color(80, 220, 120);    // verde claro
        if (e instanceof EmpresaEntretenimiento) return new Color(255, 0, 150); // fucsia
        return Color.WHITE;
    }
}
