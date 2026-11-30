/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author javim
 */
public abstract class Actividad {

    private int puntaje;
    private String retroalimentacion;
    private boolean cronometrada;

    public int getPuntaje() {
        return puntaje;
    }

    public String getRetroalimentacion() {
        return retroalimentacion;
    }

    public boolean isCronometrada() {
        return cronometrada;
    }
    
    //Métodos abstractos de la clase Actividad
    public abstract String obtenerInstrucciones();
    public abstract String[] getOpciones();
    public abstract int getIndiceCorrecto();
    
    

}
