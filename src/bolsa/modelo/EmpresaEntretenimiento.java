package bolsa.modelo;

public class EmpresaEntretenimiento extends Empresa {
    public EmpresaEntretenimiento(String nombre, double precioInicial) {
        super(nombre, precioInicial);
    }

    @Override
    public void calcularTendencia() throws CambioBruscoException {

    }

    @Override
    public void actualizarPrecio() {

    }
}
