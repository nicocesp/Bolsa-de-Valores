package bolsa.modelo;

public class EmpresaAlimentos extends Empresa {

    public EmpresaAlimentos(String nombre, double precioInicial) {
        super(nombre, precioInicial);
    }

    @Override
    public void calcularTendencia() {
        // En este tipo de empresa, la tendencia cambia de forma más estable.
        double cambio = (Math.random() - 0.5) * 2;
        precioAccion = Math.max(5, precioAccion + cambio);

        if (cambio > 0.5)
            tendencia = Tendencia.ALZA;
        else if (cambio < -0.5)
            tendencia = Tendencia.BAJA;
        else
            tendencia = Tendencia.ESTABLE;
    }

    @Override
    public void actualizarPrecio() {

    }
}
