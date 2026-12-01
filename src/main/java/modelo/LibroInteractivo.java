/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author javim
 */
public class LibroInteractivo {

    private ArrayList<Capitulo> capitulos = new ArrayList<>();
    private Progreso progreso;

    public LibroInteractivo() {
        ContenidoLibro.cargar(capitulos);
        progreso = new Progreso(capitulos);
    }

    public Capitulo getCapitulo(int c) {
        return capitulos.get(c);
    }

    public int cantidadCapitulos() {
        return capitulos.size();
    }

    public Progreso getProgreso() {
        return progreso;
    }

    public int totalActividades() {
        int n = 0;
        for (Capitulo c : capitulos) {
            n += c.cantidadActividades();
        }
        return n;
    }

    public int puntajeMaximo() {
        int puntaje = 0;
        for (Capitulo c : capitulos) {
            puntaje += c.puntajeMaximo();
        }
        return puntaje;
    }

    //Método para registrar el avance en los capítulos
    public int avance() {
        return Progreso.porcentaje(progreso.totalRespondidas(), totalActividades());
    }

    public void evaluar(int c, int a, int respuesta) {
        Actividad actividad = getCapitulo(c).getActividad(a);
        if (respuesta < 0 || respuesta >= actividad.getOpciones().length) {
            throw new IllegalArgumentException("Selecciona una respuesta válida antes de comprobar.");
        }

        // Interfaz y polimorfismo utilizados
        Evaluable evaluable = actividad;
        progreso.registrar(c, a, respuesta, evaluable.verificarRespuesta(respuesta), evaluable.calcularPuntaje(respuesta));
    }

}
