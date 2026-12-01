/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author javim
 */
public class EscenarioSeguro extends Actividad {

    private String[] opciones;
    private int accionRecomendada;

    public EscenarioSeguro(int id, String enunciado, String[] opciones, int accionRecomendada, int puntos, String explicacion, boolean reloj) {
        super(id, "Escenario seguro", enunciado, puntos, explicacion, reloj);
        this.opciones = opciones.clone();
        this.accionRecomendada = accionRecomendada;
    }

    @Override
    public String obtenerInstrucciones() {
        return "Lee la situación y elige la acción más segura.";
    }

    @Override
    public String[] getOpciones() {
        return opciones.clone();
    }

    @Override
    public int getIndiceCorrecto() {
        return accionRecomendada;
    }

    @Override
    public boolean verificarRespuesta(int respuesta) {
        return respuesta == accionRecomendada;
    }
}
