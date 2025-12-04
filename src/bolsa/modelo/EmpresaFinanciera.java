package bolsa.modelo;

import java.util.Random;

public class EmpresaFinanciera extends Empresa {
    private final Random random = new Random();

    public EmpresaFinanciera(String nombre, double precioInicial) {
        super(nombre, precioInicial);
    }

    @Override
    public void run() {
        while (true) {
            try {
                actualizarPrecio();
                calcularTendencia();
                Thread.sleep(1000);
            } catch (CambioBruscoException e) {
                System.out.println("⚠️ " + e.getMessage());
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    @Override
    public void actualizarPrecio() {
        // 💰 Sector financiero, menos volátil aún
        double cambio = random.nextDouble() * 5 - 2.5;
        precioAccion = Math.max(1, precioAccion + cambio);
    }

    @Override
    public void calcularTendencia() throws CambioBruscoException {
        if (precioAccion > 200) {
            tendencia = Tendencia.ALZA;
            throw new CambioBruscoException(nombre + " tuvo alza extrema (" + precioAccion + ")");
        } else if (precioAccion < 60) {
            tendencia = Tendencia.BAJA;
            throw new CambioBruscoException(nombre + " está en caída (" + precioAccion + ")");
        } else {
            tendencia = Tendencia.ESTABLE;
        }
    }
}