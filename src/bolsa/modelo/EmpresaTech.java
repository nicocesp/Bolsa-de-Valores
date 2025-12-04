package bolsa.modelo;

import java.util.Random;

import java.util.Random;

public class EmpresaTech extends Empresa {
    private final Random random = new Random();

    public EmpresaTech(String nombre, double precioInicial) {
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
        double cambio = random.nextDouble() * 15 - 7.5;
        precioAccion = Math.max(1, precioAccion + cambio);
    }

    @Override
    public void calcularTendencia() throws CambioBruscoException {
        if (precioAccion > 150) {
            tendencia = Tendencia.ALZA;
            throw new CambioBruscoException(nombre + " subió demasiado (" + precioAccion + ")");
        } else if (precioAccion < 40) {
            tendencia = Tendencia.BAJA;
            throw new CambioBruscoException(nombre + " cayó demasiado (" + precioAccion + ")");
        } else {
            tendencia = Tendencia.ESTABLE;
        }
    }
}