package bolsa.modelo;

public abstract class Empresa implements Accionable, Runnable {
    protected String nombre;
    protected double precioAccion;
    protected Tendencia tendencia;

    public Empresa(String nombre, double precioInicial) {
        this.nombre = nombre;
        this.precioAccion = precioInicial;
        this.tendencia = Tendencia.ESTABLE;
    }

    // === Métodos abstractos y de interfaz ===
    public abstract void calcularTendencia() throws CambioBruscoException;

    @Override
    public void mostrarEstado() {
        System.out.printf("%s %.2f %s%n", nombre, precioAccion, tendencia.getIcono());
    }

    // === Getters ===
    public String getNombre() { return nombre; }
    public double getPrecioAccion() { return precioAccion; }
    public Tendencia getTendencia() { return tendencia; }

    // === Setters (necesarios para el simulador) ===
    public void setPrecioAccion(double nuevoPrecio) {
        this.precioAccion = nuevoPrecio;
    }

    public void setTendencia(Tendencia nuevaTendencia) {
        this.tendencia = nuevaTendencia;
    }

    // === Hilo de ejecución (opcional) ===
    @Override
    public void run() {
        // No hace nada por sí sola: las actualizaciones las controla el SimuladorBolsa
    }
}
