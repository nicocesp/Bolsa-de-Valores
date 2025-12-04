package bolsa.controlador.SimuladorBolsa;

import bolsa.modelo.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SimuladorBolsa {

    private final List<Empresa> empresas = new ArrayList<>();
    private int velocidad = 1000; // milisegundos entre actualizaciones

    public SimuladorBolsa() {

        // 🧠 Empresas de distintos sectores simuladas
        empresas.add(new EmpresaTech("WeissTech", 100));
        empresas.add(new EmpresaEnergia("ColEnergia", 70));
        empresas.add(new EmpresaFinanciera("BancoNova", 90));
        empresas.add(new EmpresaAuto("AndesMotors", 85));
        empresas.add(new EmpresaFarma("BioAndina", 60));
        empresas.add(new EmpresaTelecom("Conectiva", 75));
        empresas.add(new EmpresaAlimentos("NutriCol", 65));
        empresas.add(new EmpresaEntretenimiento("CineVerse", 95));
    }

    public List<Empresa> getEmpresas() {
        return empresas;
    }

    /** Ajusta la velocidad desde el slider */
    public void setVelocidad(int milisegundos) {
        this.velocidad = Math.max(200, milisegundos);
    }

    /** Inicia un hilo por empresa */
    public void iniciar() {
        for (Empresa empresa : empresas) {
            Thread hilo = new Thread(() -> simularEmpresa(empresa));
            hilo.setDaemon(true); // se cierra con la app
            hilo.start();
        }
    }

    /** Simulación individual por empresa */
    private void simularEmpresa(Empresa e) {
        Random rand = new Random();

        while (true) {
            try {
                // 🎢 Movimiento base
                double cambio = (rand.nextDouble() - 0.5) * 12;

                // ⚡ Picos bruscos
                if (rand.nextDouble() < 0.06) {
                    double factor = rand.nextBoolean() ? 4.0 : -3.5;
                    cambio *= factor;
                }

                // Ajuste por sector
                if (e instanceof EmpresaTech)
                    cambio *= 1.6;
                else if (e instanceof EmpresaEnergia)
                    cambio *= 0.8;
                else if (e instanceof EmpresaFinanciera)
                    cambio *= 1.0;
                else if (e instanceof EmpresaAuto)
                    cambio *= 1.2;
                else if (e instanceof EmpresaFarma)
                    cambio *= 1.4;
                else if (e instanceof EmpresaTelecom)
                    cambio *= 1.0;
                else if (e instanceof EmpresaAlimentos)
                    cambio *= 0.9;
                else if (e instanceof EmpresaEntretenimiento)
                    cambio *= 1.5;

                // Aplica cambio con mínimo
                double nuevoPrecio = Math.max(5, e.getPrecioAccion() + cambio);
                e.setPrecioAccion(nuevoPrecio);

                // Tendencia
                if (cambio > 0.8)
                    e.setTendencia(Tendencia.ALZA);
                else if (cambio < -0.8)
                    e.setTendencia(Tendencia.BAJA);
                else
                    e.setTendencia(Tendencia.ESTABLE);

                Thread.sleep(velocidad);

            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public static void main(String[] args) {
        SimuladorBolsa s = new SimuladorBolsa();
        s.iniciar();
    }
}
