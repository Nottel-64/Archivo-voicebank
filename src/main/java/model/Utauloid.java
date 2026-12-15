package model;

public class Utauloid extends VoiceBank implements Copyright {

    private static final double CostoBase = 15000;
    private static final double RecargoCopyright = 1.7;
    private static final double RecargoUpdate = 0.9;
    private static final double MinimoConCopyright = 5000;
    private static final double MinimoSinCopyright = 0;

    private int ultimaUpdate;
    private boolean copyright;

    public Utauloid() {
    }

    public Utauloid(String nombre, double maxOctavas, double minOctavas, int ultimaUpdate) {
        super(nombre, maxOctavas, minOctavas);
        setUltimaUpdate(ultimaUpdate);
    }

    public int getUltimaUpdate() { return ultimaUpdate; }

    public void setUltimaUpdate(int ultimaUpdate) {
        if (ultimaUpdate < 0) {
            throw new IllegalArgumentException("ERROR ULTIMA UPDATE: no puede ser negativa.");
        }
        this.ultimaUpdate = ultimaUpdate;
    }

    @Override
    public String getTipo() {
        return "Utauloid";
    }

    @Override
    public double calcularCostofinal() {
        double total = CostoBase;
        if (copyright) {
            total *= RecargoCopyright;
        }
        for (int i = 0; i < ultimaUpdate; i++) {
            total *= RecargoUpdate;
        }
        double minimo = copyright ? MinimoConCopyright : MinimoSinCopyright;
        return Math.max(total, minimo);
    }

    @Override
    public void copyRight(boolean copyright) {
        this.copyright = copyright;
    }

    @Override
    public boolean tieneCopyright() {
        return copyright;
    }

}
