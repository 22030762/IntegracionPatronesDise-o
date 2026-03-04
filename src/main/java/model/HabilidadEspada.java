package model;

public class HabilidadEspada implements Habilidad {
    @Override
    public void usar() {
        System.out.println("Ataque con espada");
    }
    @Override
    public String getNombre() {
        return "Swing";
    }
}
