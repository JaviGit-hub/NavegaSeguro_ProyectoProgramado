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
public class ContenidoLibro {

    public static void cargar(ArrayList<Capitulo> capitulos) {
        Capitulo c;

        //CONTENIDO CAPÍTULO 1
        c = new Capitulo(1, "Contraseñas seguras", "Protege el acceso a tus cuentas.", "Crear contraseñas largas, únicas y aplicar una segunda verificación.", "candado.png");
        c.agregarSeccion(new Seccion(1, "Contraseñas resistentes", "Una contraseña larga y difícil de adivinar reduce el riesgo de que alguien entre a tu cuenta. Evita nombres, fechas y secuencias. No repitas contraseñas entre servicios.", "Una frase de varias palabras aleatorias puede ser más fácil de recordar que una cadena corta.", "Usa un gestor de contraseñas confiable para crear y guardar claves únicas."));
        c.agregarSeccion(new Seccion(2, "Doble protección", "La autenticación en dos pasos pide una comprobación adicional. Si alguien roba tu contraseña, aún necesitará ese segundo factor. Nunca compartas códigos de verificación.", "Una aplicación de autenticación solicita un código al entrar desde un dispositivo nuevo.", "Activa la verificación en dos pasos y guarda los códigos de recuperación en un sitio seguro."));
        c.agregarActividad(new SeleccionUnica(1, "¿Cuál es la contraseña más resistente de estas opciones?", new String[]{"12345678", "nombre2026", "Sol!Luna_01_Tierra", "password"}, 2, 10, "La opción elegida como correcta es más larga y menos predecible. No uses literalmente una clave de ejemplo.", false));
        c.agregarActividad(new VerdaderoFalso(2, "Es recomendable utilizar la misma contraseña en todas las cuentas.", false, 10, "Una filtración en un servicio podría permitir el acceso a los demás. Utiliza una clave distinta en cada cuenta.", false));
        c.agregarActividad(new EscenarioSeguro(3, "Un compañero te pide el código que acaba de llegar a tu teléfono para ayudarte a entrar. ¿Qué haces?", new String[]{"Se lo envío por chat", "No comparto el código y verifico el acceso", "Publico el código en un grupo"}, 1, 10, "Los códigos son personales. Compartirlos puede permitir que otra persona acceda a tu cuenta.", true));
        c.agregarActividad(new SeleccionUnica(4, "¿Qué herramienta ayuda a guardar claves diferentes?", new String[]{"Un gestor de contraseñas confiable", "Una publicación pública", "Un nombre de usuario"}, 0, 10, "Un gestor confiable permite generar y guardar claves únicas sin tener que memorizarlas todas.", false));
        capitulos.add(c);

        //CONTENIDO CAPÍTULO 2
        //CONTENIDO CAPÍTULO 3
        //CONTENIDO CAPÍTULO 4
        //CONTENIDO CAPÍTULO 5
    }
}
