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
public class Capitulo extends ElementoLibro {

    private String objetivo;
    private String imagen;

    //ArrayList
    private ArrayList<Seccion> secciones = new ArrayList<>();
    private ArrayList<Actividad> actividades = new ArrayList<>();

    public Capitulo(int id, String titulo, String descripcion, String objetivo, String imagen) {
        super(id, titulo, descripcion);
        this.objetivo = objetivo;
        this.imagen = imagen;
    }

    //Métodos Getters
    public String getObjetivo() {
        return objetivo;
    }

    public String getImagen() {
        return imagen;
    }

    public Seccion getSeccion(int i) {
        return secciones.get(i);
    }

    public Actividad getActividad(int i) {
        return actividades.get(i);
    }

    //Método para agregar secciones
    public void agregarSeccion(Seccion s) {
        secciones.add(s);
    }

    //Método para agregar actividades
    public void agregarActividad(Actividad a) {
        actividades.add(a);
    }

    //Métodos para retornar la cantidad de secciones y actividades dentro de sus ArrayList
    public int cantidadSecciones() {
        return secciones.size();
    }

    public int cantidadActividades() {
        return actividades.size();
    }

    //Método para calcular el puntaje de la sesión
    public int puntajeMaximo() {
        int total = 0;
        for (Actividad a : actividades) {
            total += a.getPuntaje();
        }
        return total;
    }

}
