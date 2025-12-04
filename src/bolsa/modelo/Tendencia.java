package bolsa.modelo;

public enum Tendencia {
    ALZA("📈"), BAJA("📉"), ESTABLE("➖");
    private final String icono;
    Tendencia(String i){ this.icono = i; }
    public String getIcono(){ return icono; }
}