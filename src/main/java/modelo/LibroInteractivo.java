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

    public int totalActividades() {
        int n = 0;
        return n;
    }

    public int puntajeMaximo() {
        int puntaje = 0;
        return puntaje;
    }

}
