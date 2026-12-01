/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author javim
 */
public class SeleccionUnica extends Actividad {

    private String[] opciones;
    private int indiceCorrecto;

    public SeleccionUnica(int id, String enunciado, String[] opciones, int indiceCorrecto, int puntos, String explicacion, boolean reloj) {
        super(id, "Selección única", enunciado, puntos, explicacion, reloj);
        this.opciones = opciones.clone();
        this.indiceCorrecto = indiceCorrecto;
    }

    @Override
    public String[] getOpciones() {
        return opciones.clone();
    }

    @Override
    public int getIndiceCorrecto() {
        return indiceCorrecto;
    }

    @Override
    public String obtenerInstrucciones() {
        return "Selecciona una sola respuesta.";
    }

    @Override
    public boolean verificarRespuesta(int respuesta) {
        return respuesta == indiceCorrecto;
    }
}
