package model;

public abstract class VoiceBank {

    private int id;
    private String nombre;
    private double maxOctavas;
    private double minOctavas;

    protected VoiceBank() {
    }

    public VoiceBank(String nombre, double maxOctavas, double minOctavas) {
        setNombre(nombre);
        setMaxOctavas(maxOctavas);
        setMinOctavas(minOctavas);
    }

    public abstract double calcularCostofinal();

    public abstract String getTipo();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("ERROR NOMBRE: no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public double getMaxOctavas() { return maxOctavas; }
    public void setMaxOctavas(double maxOctavas) {
        if ( maxOctavas < 1.5 || maxOctavas > 3.5 ) {
            throw new IllegalArgumentException("ERROR OCTVA MINIMA: Debe ser en el rango de 1.5 y 3.5\n Respetar punto decimal.");
        }
        this.maxOctavas = maxOctavas;
    }

    public double getMinOctavas() { return minOctavas; }
    public void setMinOctavas(double minOctavas) {
        if ( minOctavas < 1.5 || minOctavas > 3.5 ) {
            throw new IllegalArgumentException("ERROR OCTVA MAXIMA: Debe ser en el rango de 1.5 y 3.5\n Respetar punto decimal.");
        }
        this.minOctavas = minOctavas;
    }

    @Override
    public String toString() {
        return "VoiceBank ( " + getTipo() + ". ) Nombre: " + nombre + ". ";
    }
}
