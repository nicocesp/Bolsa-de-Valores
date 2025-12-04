package bolsa.modelo;

public class EmpresaAuto extends Empresa {
    public EmpresaAuto(String nombre, double precioInicial) {
        super(nombre, precioInicial);
    }

    @Override
    public void calcularTendencia() throws CambioBruscoException {

    }

    @Override
    public void actualizarPrecio() {

    }
}