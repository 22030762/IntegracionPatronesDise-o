import model.*;

public class Main {

    public static void main(String[] args) {

        Personaje guerrero = PersonajeFactory
                .crearBuilder(PersonajeFactory.TipoPersonaje.GUERRERO)
                .agregarHabilidad(new HabilidadEspada())
                .agregarHabilidad(new HabilidadEscudo())
                .build();

        guerrero.mostrarFicha();
        guerrero.usarTodasLasHabilidades();

        System.out.println();

         Personaje mago = PersonajeFactory
                .crearBuilder(PersonajeFactory.TipoPersonaje.MAGO)
                .agregarHabilidad(new HabilidadBolaDeFuego())
                .agregarHabilidad(new HabilidadTeletransporte())
                .agregarHabilidad(new HabilidadEscudo())
                .build();

         mago.mostrarFicha();
         mago.usarTodasLasHabilidades();

        Personaje vecna = PersonajeFactory
                .crearBuilder(PersonajeFactory.TipoPersonaje.VECNA)
                .agregarHabilidad(new HabilidadEspada())
                .agregarHabilidad(new HabilidadEscudo())
                .agregarHabilidad(new HabilidadBolaDeFuego())
                .agregarHabilidad(new HabilidadTeletransporte())
                .build();

        vecna.mostrarFicha();
        vecna.usarTodasLasHabilidades();

        System.out.println();
    }
}
