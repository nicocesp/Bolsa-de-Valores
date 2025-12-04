package bolsa.modelo;

public class EmpresaFarma extends Empresa {
    public EmpresaFarma(String nombre, double precioInicial) {
        super(nombre, precioInicial);
    }

    @Override
    public void calcularTendencia() throws CambioBruscoException {

    }

    @Override
    public void actualizarPrecio() {

    }
}