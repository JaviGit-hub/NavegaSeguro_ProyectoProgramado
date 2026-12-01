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
public class Capitulo {

    private String objetivo;
    private String imagen;

    //ArrayList
    private ArrayList<Seccion> secciones = new ArrayList<>();
    private ArrayList<Actividad> actividades = new ArrayList<>();

    //Métodos Getters
    public String getObjetivo() {
        return objetivo;
    }

    public String getImagen() {
        return imagen;
    }

    public int puntajeMaximo() {
        int total = 0;

        return total;
    }

}
