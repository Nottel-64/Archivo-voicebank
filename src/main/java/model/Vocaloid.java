package model;

public class Vocaloid extends VoiceBank {

    private static final double CostoBase = 80000;
    private static final double RecargoDemo = 1.5;
    private static final double RecargoPreReserva = 0.3;

    private boolean tieneDemo;
    private boolean sePuedePreReservar;

    public Vocaloid() {
    }

    public Vocaloid(String nombre, double maxOctavas, double minOctavas,
                    boolean tieneDemo, boolean sePuedePreReservar) {
        super(nombre, maxOctavas, minOctavas);
        this.tieneDemo = tieneDemo;
        this.sePuedePreReservar = sePuedePreReservar;
    }

    public boolean isTieneDemo() { return tieneDemo; }
    public void setTieneDemo(boolean tieneDemo) { this.tieneDemo = tieneDemo; }

    public boolean isSePuedePreReservar() { return sePuedePreReservar; }
    public void setSePuedePreReservar(boolean sePuedePreReservar) { this.sePuedePreReservar = sePuedePreReservar; }

    @Override
    public String getTipo() {
        return "Vocaloid";
    }

    @Override
    public double calcularCostofinal() {
        double total = CostoBase;
        if (tieneDemo) {
            total *= RecargoDemo;
        }
        if (sePuedePreReservar) {
            total *= (1 + RecargoPreReserva);
        }
        return total;
    }


}
