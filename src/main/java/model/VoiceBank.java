package model;

public abstract class VoiceBank {

    private String Name;
    private int Mghz;
    private int Genero;
    private int FechaCreado;

    public VoiceBank() {
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getMghz() {
        return Mghz;
    }

    public void setMghz(int mghz) {
        Mghz = mghz;
    }

    public int getGenero() {
        return Genero;
    }

    public void setGenero(int genero) {
        Genero = genero;
    }

    public int getFechaCreado() {
        return FechaCreado;
    }

    public void setFechaCreado(int fechaCreado) {
        FechaCreado = fechaCreado;
    }

    @Override
    public String toString() {
        return "VoiceBank = " +
                "\n Name: " + Name +
                "\n Mghz:" + Mghz +
                "\n Genero: " + Genero +
                "\n FechaCreado: " + FechaCreado;
    }
}
