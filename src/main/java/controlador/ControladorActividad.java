/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import javax.swing.Timer;
import modelo.*;
import vista.*;

/**
 *
 * @author javim
 */
public class ControladorActividad {

    private final ControladorPrincipal app;
    private int capitulo;
    private int indice;
    private Timer reloj;
    private int segundos;

    public ControladorActividad(ControladorPrincipal app) {
        this.app = app;
    }

    public void abrir(int c) {
        capitulo = c;
        app.libro().getProgreso().visitar(c);
        indice = app.libro().getProgreso().primeraPendiente(c);
        if (indice < 0) {
            app.progreso().capitulo(c);
            return;
        }
        mostrar();
    }

    private Actividad actual() {
        return app.libro().getCapitulo(capitulo).getActividad(indice);
    }

    private void mostrar() {
        Capitulo c = app.libro().getCapitulo(capitulo);
        Actividad a = actual();
        PanelActividad panel = new PanelActividad(c.getTitulo(), indice + 1, c.cantidadActividades(), a.obtenerInstrucciones(), a.getDescripcion(), a.getOpciones(), a.isCronometrada(), this::comprobar, () -> app.navegacion().abrir(capitulo), app.navegacion()::menu);
        app.mostrarPanel(panel);
        if (a.isCronometrada()) {
            segundos = 0;
            panel.mostrarTiempo(segundos);
            // Timer actualiza los componentes Swing en el hilo de eventos.
            reloj = new Timer(1000, e -> {
                segundos++;
                panel.mostrarTiempo(segundos);
            });
            reloj.start();
        }
    }

    public void detenerReloj() {
        if (reloj != null) {
            reloj.stop();
            reloj = null;
        }
    }

    public void comprobar(int respuesta) {
        if (!(app.ventana().getContentPane() instanceof PanelActividad)) {
            return;
        }
        try {
            app.libro().evaluar(capitulo, indice, respuesta);
            detenerReloj();
            retroalimentacion();
        } catch (IllegalArgumentException | IllegalStateException e) {
            app.ventana().aviso(e.getMessage());
        } catch (IndexOutOfBoundsException e) {
            app.ventana().aviso("La actividad no está disponible. Regresa a capítulos.");
            app.navegacion().capitulos();
        }
    }

    private void retroalimentacion() {
        Actividad a = actual();
        Progreso p = app.libro().getProgreso();
        String[] opciones = a.getOpciones();
        app.mostrarPanel(new PanelRetroalimentacion(p.esAcierto(capitulo, indice), a.getDescripcion(), opciones[p.getRespuesta(capitulo, indice)], opciones[a.getIndiceCorrecto()], a.getRetroalimentacion(), p.getPuntos(capitulo, indice), a.getPuntaje(), () -> app.navegacion().abrir(capitulo), () -> abrir(capitulo), app.navegacion()::menu));
    }

}
