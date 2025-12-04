package bolsa.modelo;

import java.util.Random;

public class EmpresaEnergia extends Empresa {
    private final Random random = new Random();

    public EmpresaEnergia(String nombre, double precioInicial) {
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
        // 🔋 Cambios más estables (energía es menos volátil)
        double cambio = random.nextDouble() * 8 - 4; // entre -4 y +4
        precioAccion = Math.max(1, precioAccion + cambio);
    }

    @Override
    public void calcularTendencia() throws CambioBruscoException {
        if (precioAccion > 120) {
            tendencia = Tendencia.ALZA;
            throw new CambioBruscoException(nombre + " subió mucho (" + precioAccion + ")");
        } else if (precioAccion < 30) {
            tendencia = Tendencia.BAJA;
            throw new CambioBruscoException(nombre + " cayó demasiado (" + precioAccion + ")");
        } else {
            tendencia = Tendencia.ESTABLE;
        }
    }
}