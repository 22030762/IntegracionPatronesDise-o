package model;

public class HabilidadEscudo implements Habilidad {
    @Override
    public void usar() {
        System.out.println("Escudo activado");
    }
    @Override
    public String getNombre() {
        return "Escudo";
    }
}
