package model;

public class HabilidadTeletransporte implements Habilidad{
    @Override
    public void usar() {
        System.out.println("Teletransporte ha sido activado");
    }
    @Override
    public String getNombre() {
        return "TP";
    }
}
