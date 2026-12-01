/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author javim
 */
public class VerdaderoFalso extends Actividad {

    private boolean respuestaCorrecta;

    public VerdaderoFalso(int id, String enunciado, boolean correcta, int puntos, String explicacion, boolean reloj) {
        super(id, "Verdadero o falso", enunciado, puntos, explicacion, reloj);
        respuestaCorrecta = correcta;
    }

    @Override
    public String[] getOpciones() {
        return new String[]{"Verdadero", "Falso"};
    }

    @Override
    public int getIndiceCorrecto() {
        return respuestaCorrecta ? 0 : 1;
    }

    @Override
    public String obtenerInstrucciones() {
        return "Determina si la afirmación es verdadera o falsa.";
    }

    @Override
    public boolean verificarRespuesta(int respuesta) {
        if (respuesta == 0) {
            return respuestaCorrecta;
        }
        if (respuesta == 1) {
            return !respuestaCorrecta;
        }
        return false;
    }
}
