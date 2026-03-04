package view;

import model.Personaje;

public class PersonajeView {
    public void mostrarFicha(Personaje personaje) {
        personaje.mostrarFicha();
    }

    public void mostrarEjecucionHabilidades(Personaje personaje) {
        personaje.usarTodasLasHabilidades();
    }
}
