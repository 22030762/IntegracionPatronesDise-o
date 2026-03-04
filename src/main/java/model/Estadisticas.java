package model;

public class Estadisticas {
    private int fuerza;
    private int inteligencia;
    private int velocidad;
    private int resistencia;
    private int suerte;
    private int carisma;

    public Estadisticas(int fuerza, int inteligencia, int velocidad, int resistencia, int suerte, int carisma) {
        this.fuerza      = fuerza;
        this.inteligencia = inteligencia;
        this.velocidad   = velocidad;
        this.resistencia = resistencia;
        this.suerte      = suerte;
        this.carisma     = carisma;
    }

    @Override
    public String toString() {
        return String.format(
                " Fuerza: %d%n Inteligencia: %d%n Velocidad: %d%n Resistencia: %d%n Suerte: %d%n Carisma: %d%n",
                fuerza, inteligencia, velocidad, resistencia, suerte, carisma
        );
    }
}
