package model;

public class HabilidadBolaDeFuego implements Habilidad{
    @Override
    public void usar() {
        System.out.println("Ataque con bola de fuego");
    }
    @Override
    public String getNombre() {
        return "Fireball";
    }
}
