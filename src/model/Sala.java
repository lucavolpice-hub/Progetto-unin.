package model;

public class Sala {
    private int capienza;
    private TipoSala tipo;

    public Sala(int capienza, TipoSala tipo) {
        this.capienza = capienza;
        this.tipo = tipo;
    }

    public int getCapienza() { return capienza; }
    public void setCapienza(int capienza) { this.capienza = capienza; }
    public TipoSala getTipo() { return tipo; }
    public void setTipo(TipoSala tipo) { this.tipo = tipo; }
}