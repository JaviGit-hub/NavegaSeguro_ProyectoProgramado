/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.*;
import vista.*;

/**
 *
 * @author javim
 */
public class ControladorProgreso {

    private final ControladorPrincipal app;

    public ControladorProgreso(ControladorPrincipal app) {
        this.app = app;
    }

    public void general() {
        LibroInteractivo l = app.libro();
        Progreso p = l.getProgreso();
        String detalle = "RESULTADOS POR CAPÍTULO\n";
        for (int c = 0; c < l.cantidadCapitulos(); c++) {
            detalle += (c + 1) + ". " + l.getCapitulo(c).getTitulo() + ": " + p.correctas(c) + " aciertos, " + p.errores(c) + " errores · " + p.estado(c) + "\n";
        }
        app.mostrarPanel(new PanelResultados("Resultados generales", p.totalRespondidas(), l.totalActividades(), p.totalCorrectas(), p.totalErrores(), p.totalPuntos(), l.puntajeMaximo(), Progreso.porcentaje(p.totalCorrectas(), p.totalRespondidas()), l.avance(), detalle, app.navegacion()::capitulos, app.navegacion()::menu, null, this::reiniciar));
    }

    public void capitulo(int c) {
        LibroInteractivo l = app.libro();
        Progreso p = l.getProgreso();
        Capitulo cap = l.getCapitulo(c);
        String detalle = "DETALLE DE ACTIVIDADES\n";
        for (int a = 0; a < cap.cantidadActividades(); a++) {
            String estado = p.getRespuesta(c, a) == -1 ? "Pendiente" : p.esAcierto(c, a) ? "Correcta" : "Incorrecta";
            detalle += "Actividad " + (a + 1) + " · " + estado + " · " + p.getPuntos(c, a) + " puntos\n";
        }
        Runnable siguiente = null;
        if (c + 1 < l.cantidadCapitulos()) {
            siguiente = () -> app.navegacion().abrir(c + 1);
        }
        app.mostrarPanel(new PanelResultados("Resultados: " + cap.getTitulo(), p.respondidas(c), cap.cantidadActividades(), p.correctas(c), p.errores(c), p.puntos(c), cap.puntajeMaximo(), Progreso.porcentaje(p.correctas(c), p.respondidas(c)), l.avance(), detalle, app.navegacion()::capitulos, app.navegacion()::menu, siguiente, this::reiniciar));
    }

    public void reiniciar() {
        if (app.ventana().confirmar("¿Iniciar un nuevo intento? Se borrarán todas las respuestas y el progreso.")) {
            app.libro().getProgreso().reiniciar();
            app.navegacion().menu();
        }
    }

}
