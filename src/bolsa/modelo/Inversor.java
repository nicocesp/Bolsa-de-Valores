package bolsa.modelo;

import java.util.HashMap;
import java.util.Map;

public class Inversor {
    private String nombre;
    private double capital;
    private final Map<String, Integer> cartera = new HashMap<>();

    public Inversor(String nombre, double capitalInicial) {
        this.nombre = nombre;
        this.capital = capitalInicial;
    }

    // 🟢 Método para comprar acciones
    public boolean comprar(String empresa, double precio) {
        if (capital >= precio) {
            capital -= precio;
            cartera.put(empresa, cartera.getOrDefault(empresa, 0) + 1);
            return true;
        }
        return false;
    }

    // 🔴 Método para vender acciones
    public boolean vender(String empresa, double precio) {
        if (cartera.getOrDefault(empresa, 0) > 0) {
            cartera.put(empresa, cartera.get(empresa) - 1);
            capital += precio;
            return true;
        }
        return false;
    }

    // 💰 Obtener capital actual
    public double getCapital() {
        return capital;
    }

    // 📈 Obtener cartera de empresas
    public Map<String, Integer> getCartera() {
        return cartera;
    }

    // 👤 Obtener nombre del inversor (necesario para la GUI)
    public String getNombre() {
        return nombre;
    }

    // ✏️ Cambiar el nombre si se desea
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // 📊 Añadido útil: valor total del portafolio (opcional)
    public double calcularValorTotal(Map<String, Double> preciosActuales) {
        double total = capital;
        for (String empresa : cartera.keySet()) {
            double precio = preciosActuales.getOrDefault(empresa, 0.0);
            total += cartera.get(empresa) * precio;
        }
        return total;
    }
}