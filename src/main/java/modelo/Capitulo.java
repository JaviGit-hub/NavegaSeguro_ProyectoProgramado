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
    
    public void agregarSeccion(Seccion s) {
        secciones.add(s);
    }
    
    public void agregarActividad(Actividad a) {
        actividades.add(a);
    }

    public int puntajeMaximo() {
        int total = 0;

        return total;
    }

}
