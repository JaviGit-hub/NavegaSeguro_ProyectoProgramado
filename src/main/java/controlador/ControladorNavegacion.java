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
public class ControladorNavegacion {

    private final ControladorPrincipal app;
    private int capitulo;
    private int seccion;

    public ControladorNavegacion(ControladorPrincipal app) {
        this.app = app;
    }

    public void inicio() {
        app.mostrarPanel(new PanelInicio(app.imagen("portada.png"), this::menu, app::cerrar));
    }

    public void menu() {
        LibroInteractivo l = app.libro();
        app.mostrarPanel(new PanelMenu(l.avance(), l.getProgreso().totalRespondidas(), l.totalActividades(), this::capitulos, this::continuarActividades, app.progreso()::general, app.progreso()::reiniciar, this::ayuda, this::inicio, app::cerrar));
    }

    public void capitulos() {
        LibroInteractivo l = app.libro();
        int n = l.cantidadCapitulos();
        String[] titulos = new String[n];
        String[] estados = new String[n];
        for (int i = 0; i < n; i++) {
            titulos[i] = l.getCapitulo(i).getTitulo();
            estados[i] = l.getProgreso().estado(i);
        }
        app.mostrarPanel(new PanelCapitulos(titulos, estados, this::abrir, this::menu));
    }

    public void abrir(int c) {
        if (c < 0 || c >= app.libro().cantidadCapitulos()) {
            app.ventana().aviso("El capítulo no existe.");
            return;
        }
        capitulo = c;
        seccion = 0;
        app.libro().getProgreso().visitar(c);
        contenido();
    }

    public void contenido() {
        Capitulo c = app.libro().getCapitulo(capitulo);
        Seccion s = c.getSeccion(seccion);
        app.mostrarPanel(new PanelContenido(c.getTitulo(), c.getObjetivo(), s.getTitulo(), s.getDescripcion(), s.getEjemplo(), s.getConsejo(), seccion + 1, c.cantidadSecciones(), app.imagen(c.getImagen()), this::anterior, this::siguiente, () -> app.actividad().abrir(capitulo), () -> app.progreso().capitulo(capitulo), this::capitulos, this::menu));
    }

    private void anterior() {
        if (seccion > 0) {
            seccion--;
            contenido();
        }
    }

    private void siguiente() {
        if (seccion + 1 < app.libro().getCapitulo(capitulo).cantidadSecciones()) {
            seccion++;
            contenido();
        }
    }

    public void continuarActividades() {
        for (int c = 0; c < app.libro().cantidadCapitulos(); c++) {
            if (app.libro().getProgreso().primeraPendiente(c) >= 0) {
                app.actividad().abrir(c);
                return;
            }
        }
        app.progreso().general();
    }

    public void ayuda() {
        app.mostrarPanel(new PanelAcercaDe(this::menu));
    }

    public void actualizarImagen() {
        if (app.ventana().getContentPane() instanceof PanelInicio) {
            inicio();
        } else if (app.ventana().getContentPane() instanceof PanelContenido) {
            contenido();
        }
    }

}
