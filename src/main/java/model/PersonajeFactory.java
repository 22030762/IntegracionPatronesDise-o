package model;

//patron factory que encapsula cual builder crear
public class PersonajeFactory {

    public enum TipoPersonaje {
        GUERRERO,
        MAGO,
        VECNA
    }

    public static Personaje.PersonajeBuilder crearBuilder(TipoPersonaje tipo) {
        switch (tipo) {
            case GUERRERO:
                return new Personaje.GuerreroBuilder();
            case MAGO:
                return new Personaje.MagoBuilder();
            case VECNA:
                return new Personaje.VecnaBuilder();
            default:
                throw new IllegalArgumentException("Tipo de personaje no reconocido: " + tipo);
        }
    }
}
