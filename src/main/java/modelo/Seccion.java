/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author javim
 */
public class Seccion extends ElementoLibro {

    private String ejemplo;
    private String consejo;

    public Seccion(int id, String titulo, String descripcion) {
        super(id, titulo, descripcion);
        this.ejemplo = ejemplo;
        this.consejo = consejo;
    }

    //Métodos Getters
    public String getEjemplo() {
        return ejemplo;
    }

    public String getConsejo() {
        return consejo;
    }

}
