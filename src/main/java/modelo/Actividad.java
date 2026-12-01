/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author javim
 */
public abstract class Actividad extends ElementoLibro implements Evaluable {

    private int puntaje;
    private String retroalimentacion;
    private boolean cronometrada;

    public Actividad(int id, String titulo, String enunciado, int puntaje,
            String retroalimentacion, boolean cronometrada) {
        super(id, titulo, enunciado);
        this.puntaje = puntaje;
        this.retroalimentacion = retroalimentacion;
        this.cronometrada = cronometrada;
    }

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
    
    @Override
    public int calcularPuntaje(int respuesta) {
        return verificarRespuesta(respuesta) ? puntaje : 0;
    }

}
