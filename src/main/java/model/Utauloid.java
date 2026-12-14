package model;

public class Utauloid extends VoiceBank implements Copyright {

    private static final double CostoBase = 15000;
    private static final double RecargoCopyright = 1.7;
    private static final double RecargoUpdate = 0.9;

    private int ultimaUpdate;

    public Utauloid() {
    }

    public Utauloid(String nombre, double maxOctavas, double minOctavas, int ultimaUpdate) {
        super(nombre, maxOctavas, minOctavas);
        this.ultimaUpdate = ultimaUpdate;
    }

    @Override
    public double calcularCostofinal(){
        if () {

        }
    }

}
