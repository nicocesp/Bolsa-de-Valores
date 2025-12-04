package bolsa.modelo;

import java.util.List;

/**
 * Clase que representa un bot inversor automático.
 * Compra y vende según las tendencias de las empresas.
 */
public class BotInversor extends Thread {

    private final Inversor inversor;
    private final List<Empresa> empresas;
    private boolean activo = true;

    public BotInversor(Inversor inversor, List<Empresa> empresas) {
        this.inversor = inversor;
        this.empresas = empresas;
    }

    @Override
    public void run() {
        while (activo) {
            try {
                for (Empresa e : empresas) {
                    double precio = e.getPrecioAccion();
                    switch (e.getTendencia()) {
                        case ALZA -> {
                            if (inversor.getCapital() > precio * 1.1) {
                                inversor.comprar(e.getNombre(), precio);
                            }
                        }
                        case BAJA -> {
                            if (inversor.getCartera().getOrDefault(e.getNombre(), 0) > 0) {
                                inversor.vender(e.getNombre(), precio);
                            }
                        }
                        default -> {} // estable, no hacer nada
                    }
                }
                Thread.sleep(3000); // cada 3 segundos analiza el mercado
            } catch (InterruptedException ex) {
                activo = false;
                interrupt();
            }
        }
    }
}