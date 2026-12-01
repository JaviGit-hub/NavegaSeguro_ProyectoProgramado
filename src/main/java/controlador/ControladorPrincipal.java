/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.*;
import vista.*;
import javax.swing.*;
import java.util.HashMap;
import java.net.URL;
import java.util.concurrent.ExecutionException;

/**
 *
 * @author javim
 */
public class ControladorPrincipal {

    private LibroInteractivo libro = new LibroInteractivo();
    private VentanaPrincipal ventana;
    private ControladorNavegacion navegacion;
    private ControladorActividad actividad;
    private ControladorProgreso progreso;
    private HashMap<String, ImageIcon> imagenes = new HashMap<>();

    public static void iniciar() {
        SwingUtilities.invokeLater(() -> new ControladorPrincipal().mostrar());
    }

    public ControladorPrincipal() {
        ventana = new VentanaPrincipal(this::cerrar);
        navegacion = new ControladorNavegacion(this);
        actividad = new ControladorActividad(this);
        progreso = new ControladorProgreso(this);
    }

    public void mostrar() {
        navegacion.inicio();
        ventana.setVisible(true);
        // Carga los recursos fuera del hilo de eventos; done se ejecuta en Swing.
        SwingWorker<HashMap<String, ImageIcon>, Void> carga = new SwingWorker<>() {
            @Override
            protected HashMap<String, ImageIcon> doInBackground() {
                HashMap<String, ImageIcon> resultado = new HashMap<>();
                cargarImagen(resultado, "portada.png");
                for (int i = 0; i < libro.cantidadCapitulos(); i++) {
                    cargarImagen(resultado, libro.getCapitulo(i).getImagen());
                }
                return resultado;
            }

            @Override
            protected void done() {
                try {
                    imagenes.putAll(get());
                    // Actualiza únicamente la pantalla que está visible, sin cambiar la navegación.
                    navegacion.actualizarImagen();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    ventana.aviso("Se interrumpió la carga de imágenes. Puedes seguir leyendo.");
                } catch (ExecutionException e) {
                    ventana.aviso("No se pudieron cargar las imágenes. Puedes seguir leyendo.");
                }
            }
        };
        carga.execute();
    }

    private void cargarImagen(HashMap<String, ImageIcon> mapa, String nombre) {
        URL url = getClass().getResource("/imagenes/" + nombre);
        if (url != null) {
            mapa.put(nombre, new ImageIcon(url));
        }
    }

    public ImageIcon imagen(String nombre) {
        return imagenes.get(nombre);
    }

    public LibroInteractivo libro() {
        return libro;
    }

    public VentanaPrincipal ventana() {
        return ventana;
    }

    public ControladorNavegacion navegacion() {
        return navegacion;
    }

    public ControladorActividad actividad() {
        return actividad;
    }

    public ControladorProgreso progreso() {
        return progreso;
    }

    public void mostrarPanel(JPanel panel) {
        actividad.detenerReloj();
        ventana.mostrar(panel);
    }

    public void cerrar() {
        if (ventana.confirmar("¿Salir de Navega Seguro?\nSe perderá el progreso de esta sesión.")) {
            actividad.detenerReloj();
            ventana.dispose();
        }
    }
}
