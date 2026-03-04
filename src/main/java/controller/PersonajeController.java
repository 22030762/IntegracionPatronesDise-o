package controller;
import model.Habilidad;
import model.Personaje;
import model.PersonajeFactory;
import view.PersonajeView;

//builder+factory
public class PersonajeController {
    private PersonajeView vista;
    public PersonajeController(PersonajeView vista) {
        this.vista = vista;
    }
    public void crearYMostrarPersonaje(
            PersonajeFactory.TipoPersonaje tipo,
            Habilidad... habilidades) {

        //factory para obtener el builder
        Personaje.PersonajeBuilder builder =
                PersonajeFactory.crearBuilder(tipo);

        // añadir habilidades builder+strategy
        for (Habilidad h : habilidades) {
            builder.agregarHabilidad(h);
        }

        // constructor del personaje
        Personaje personaje = builder.build();

        // vista del personaje
        vista.mostrarFicha(personaje);
        vista.mostrarEjecucionHabilidades(personaje);
    }
}
