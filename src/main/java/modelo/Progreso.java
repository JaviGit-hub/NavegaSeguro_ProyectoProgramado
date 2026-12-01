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
public class Progreso {
   
    // -1: pendiente; 0 o más: índice de la opción que se seleccionó.
    private final int[][] respuestas;
    private final int[][] puntajesPorActividad;
    private final boolean[][] aciertos;
    private final boolean[] visitados;
    
    public Progreso(ArrayList<Capitulo> capitulos) {
        int n = capitulos.size();
        respuestas = new int[n][];
        puntajesPorActividad = new int[n][];
        aciertos = new boolean[n][];
        visitados = new boolean[n];
        for (int c = 0; c < n; c++) {
            int m = capitulos.get(c).cantidadActividades();
            respuestas[c] = new int[m];
            puntajesPorActividad[c] = new int[m];
            aciertos[c] = new boolean[m];
        }
        reiniciar();
    }

    public void visitar(int c) {
        visitados[c] = true;
    }

    public int getRespuesta(int c, int a) {
        return respuestas[c][a];
    }

    public int getPuntos(int c, int a) {
        return puntajesPorActividad[c][a];
    }

    public boolean esAcierto(int c, int a) {
        return aciertos[c][a];
    }

    public void registrar(int c, int a, int respuesta, boolean correcta, int puntos) {
        if (getRespuesta(c, a) != -1) {
            throw new IllegalStateException("Esta actividad ya fue evaluada.");
        }
        respuestas[c][a] = respuesta;
        aciertos[c][a] = correcta;
        puntajesPorActividad[c][a] = puntos;
        visitar(c);
    }

    public int respondidas(int c) {
        int n = 0;
        for (int r : respuestas[c]) {
            if (r != -1) {
                n++;
            }
        }
        return n;
    }

    public int correctas(int c) {
        int n = 0;
        for (int a = 0; a < respuestas[c].length; a++) {
            if (respuestas[c][a] != -1 && aciertos[c][a]) {
                n++;
            }
        }
        return n;
    }

    public int errores(int c) {
        return respondidas(c) - correctas(c);
    }

    public int puntos(int c) {
        int n = 0;
        for (int v : puntajesPorActividad[c]) {
            n += v;
        }
        return n;
    }

    public int totalRespondidas() {
        int n = 0;
        for (int c = 0; c < respuestas.length; c++) {
            n += respondidas(c);
        }
        return n;
    }

    public int totalCorrectas() {
        int n = 0;
        for (int c = 0; c < respuestas.length; c++) {
            n += correctas(c);
        }
        return n;
    }

    public int totalErrores() {
        return totalRespondidas() - totalCorrectas();
    }

    public int totalPuntos() {
        int n = 0;
        for (int c = 0; c < respuestas.length; c++) {
            n += puntos(c);
        }
        return n;
    }

    public String estado(int c) {
        if (respondidas(c) == respuestas[c].length) {
            return "Completado";
        }
        if (visitados[c]) {
            return "En progreso";
        }
        return "Pendiente";
    }

    public int primeraPendiente(int c) {
        for (int a = 0; a < respuestas[c].length; a++) {
            if (respuestas[c][a] == -1) {
                return a;
            }
        }
        return -1;
    }

    public static int porcentaje(int parte, int total) {
        return total == 0 ? 0 : (int) Math.round(parte * 100.0 / total);
    }

    public void reiniciar() {
        for (int c = 0; c < respuestas.length; c++) {
            visitados[c] = false;
            for (int a = 0; a < respuestas[c].length; a++) {
                respuestas[c][a] = -1;
                puntajesPorActividad[c][a] = 0;
                aciertos[c][a] = false;
            }
        }
    }

}
