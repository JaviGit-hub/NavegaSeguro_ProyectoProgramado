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
        c = new Capitulo(2, "Mensajes sospechosos", "Reconoce el phishing y los enlaces engañosos.", "Identificar señales de engaño y comprobar la identidad del remitente.", "mensaje.png");
        c.agregarSeccion(new Seccion(1, "Reconocer el phishing", "El phishing es un engaño que busca robar datos o credenciales. Suele usar urgencia, premios falsos, enlaces extraños o suplantación de una entidad.", "Un correo dice que perderás tu cuenta si no escribes tu clave en un enlace.", "No pulses enlaces inesperados. Entra al sitio por una dirección conocida."));
        c.agregarSeccion(new Seccion(2, "Verificar antes de actuar", "Comprueba el remitente, la dirección completa y el contexto. Incluso un mensaje de un contacto puede ser falso si su cuenta fue comprometida.", "Un amigo envía un archivo inesperado sin explicación.", "Pregunta por otro medio si realmente lo envió; reporta y elimina los mensajes fraudulentos."));
        c.agregarActividad(new SeleccionUnica(1, "¿Qué es una señal de phishing?", new String[]{"Un aviso que verificaste por el sitio oficial", "Un enlace que exige tu clave de inmediato", "Un mensaje que esperabas recibir"}, 1, 10, "La urgencia y la solicitud de credenciales son señales de alerta; comprueba por un canal oficial.", false));
        c.agregarActividad(new VerdaderoFalso(2, "Un mensaje con el logotipo de una empresa siempre es auténtico.", false, 10, "Los logotipos se pueden copiar. Verifica el dominio y la procedencia del mensaje.", false));
        c.agregarActividad(new EscenarioSeguro(3, "Recibes un SMS sobre un premio que no solicitaste. ¿Qué haces?", new String[]{"Pago para recibirlo", "Comparto mis datos", "Ignoro el enlace y reporto el mensaje"}, 2, 10, "Los premios inesperados pueden ser una trampa. No entregues datos ni dinero.", true));
        c.agregarActividad(new SeleccionUnica(4, "¿Cómo verificas un aviso bancario sospechoso?", new String[]{"Desde el enlace del mensaje", "Entrando por la app o web oficial conocida", "Respondiendo con mi contraseña"}, 1, 10, "Acceder por un canal oficial independiente evita el enlace potencialmente fraudulento.", false));
        capitulos.add(c);
        
        //CONTENIDO CAPÍTULO 3
        c = new Capitulo(3, "Protección de datos", "Aprende qué información debes proteger.", "Reconocer datos personales y limitar lo que se comparte.", "datos.png");
        c.agregarSeccion(new Seccion(1, "Información personal", "Datos como dirección, teléfono, ubicación, centro educativo y documentos pueden identificarte. Compartirlos sin necesidad aumenta el riesgo de fraude o acoso.", "Una foto del uniforme con ubicación puede revelar dónde estudias.", "Revisa qué aparece en tus imágenes antes de publicarlas."));
        c.agregarSeccion(new Seccion(2, "Privacidad y permisos", "Las aplicaciones pueden pedir cámara, ubicación o contactos. Concede solo los permisos necesarios y revisa quién puede ver tu perfil.", "Una aplicación de linterna no necesita acceder a tus contactos.", "Configura la privacidad y consulta a una persona adulta de confianza ante solicitudes extrañas."));
        c.agregarActividad(new SeleccionUnica(1, "¿Qué dato debes evitar publicar abiertamente?", new String[]{"Un pasatiempo general", "Tu dirección de casa", "El título de una película"}, 1, 10, "La dirección de casa permite localizarte y debe compartirse solo cuando sea necesario y seguro.", false));
        c.agregarActividad(new VerdaderoFalso(2, "Es importante revisar los permisos de las aplicaciones.", true, 10, "Limitar permisos reduce la exposición innecesaria de información personal.", false));
        c.agregarActividad(new EscenarioSeguro(3, "Un desconocido en un videojuego pregunta dónde estudias. ¿Qué haces?", new String[]{"Le envío mi horario", "Le mando una foto de la entrada", "No comparto esa información y aviso si insiste"}, 2, 10, "No debes revelar tu ubicación habitual a desconocidos. Puedes bloquear, reportar y pedir ayuda.", true));
        c.agregarActividad(new SeleccionUnica(4, "¿Qué opción reduce la exposición de tu perfil?", new String[]{"Permitir acceso solo a contactos de confianza", "Aceptar todas las solicitudes", "Publicar mi ubicación en tiempo real"}, 0, 10, "Limitar la audiencia reduce la difusión de información a personas desconocidas.", false));
        capitulos.add(c);
                
        //CONTENIDO CAPÍTULO 4
        c = new Capitulo(4, "Redes y dispositivos", "Protege tus equipos y conexiones.", "Aplicar medidas de seguridad en redes, descargas y dispositivos compartidos.", "red.png");
        c.agregarSeccion(new Seccion(1, "Conexiones seguras", "Las redes Wi-Fi públicas pueden ser inseguras. Evita operaciones sensibles en conexiones que no conoces; usa datos móviles o una red de confianza cuando sea posible. HTTPS protege la conexión, pero no garantiza que el sitio sea legítimo.", "En un café, es mejor esperar a una conexión confiable para hacer una operación bancaria.", "Desactiva la conexión automática a redes desconocidas."));
        c.agregarSeccion(new Seccion(2, "Mantener el equipo protegido", "Las actualizaciones corrigen fallas de seguridad. Descarga aplicaciones desde fuentes oficiales, bloquea la pantalla y cierra sesión cuando uses equipos compartidos.", "Al terminar una tarea en una computadora del colegio, cierra tu cuenta.", "Activa actualizaciones, bloqueo de pantalla y copias de seguridad."));
        c.agregarActividad(new VerdaderoFalso(1, "Las actualizaciones pueden corregir vulnerabilidades.", true, 10, "Las actualizaciones de seguridad solucionan fallas que podrían ser aprovechadas.", false));
        c.agregarActividad(new SeleccionUnica(2, "¿De dónde es preferible descargar una aplicación?", new String[]{"Un enlace de un desconocido", "Una tienda o sitio oficial", "Un archivo compartido sin verificar"}, 1, 10, "Las fuentes oficiales reducen el riesgo, aunque también conviene revisar la reputación y los permisos.", false));
        c.agregarActividad(new EscenarioSeguro(3, "Usaste tu correo en una computadora compartida. ¿Qué haces al terminar?", new String[]{"Cierro sesión y no guardo mi contraseña", "Dejo la cuenta abierta", "Solo cierro la pestaña"}, 0, 10, "Cerrar sesión evita que el siguiente usuario acceda a tu cuenta.", true));
        c.agregarActividad(new SeleccionUnica(4, "¿Qué conviene hacer antes de una operación sensible en una red pública?", new String[]{"Desactivar el bloqueo", "Compartir la contraseña", "Esperar a una red confiable o usar datos móviles"}, 2, 10, "Una conexión confiable reduce riesgos frente a redes desconocidas.", false));
        capitulos.add(c);
        
        //CONTENIDO CAPÍTULO 5
        c = new Capitulo(5, "Comportamiento responsable", "Convive con respeto y criterio en internet.", "Tomar decisiones responsables y reaccionar ante el acoso o contenido dudoso.", "respeto.png");
        c.agregarSeccion(new Seccion(1, "Huella digital y respeto", "Lo que publicas puede permanecer en línea aunque lo borres. Respeta a otras personas y pide permiso antes de compartir sus fotos o información.", "Un meme con la foto de un compañero puede hacerle daño.", "Piensa antes de publicar y considera las consecuencias."));
        c.agregarSeccion(new Seccion(2, "Actuar ante problemas", "Si recibes mensajes de acoso, evita responder con agresiones. Guarda evidencia de forma segura, bloquea, reporta y busca ayuda de una persona adulta de confianza. Comprueba fuentes antes de compartir noticias.", "En un grupo circula una acusación sin pruebas sobre un compañero.", "No reenvíes información dañina o no verificada."));
        c.agregarActividad(new SeleccionUnica(1, "Antes de publicar una foto de otra persona, ¿qué debes hacer?", new String[]{"Pedir su permiso", "Etiquetarla sin consultar", "Publicarla en todos los grupos"}, 0, 10, "Solicitar permiso respeta la privacidad y la decisión de la otra persona.", false));
        c.agregarActividad(new VerdaderoFalso(2, "Borrar una publicación garantiza que nadie conserve una copia.", false, 10, "Otras personas pueden haber guardado capturas o copias. Reflexiona antes de publicar.", false));
        c.agregarActividad(new EscenarioSeguro(3, "Un grupo se burla de un compañero. ¿Qué haces?", new String[]{"Comparto las burlas", "No participo, reporto y busco ayuda", "Respondo con insultos"}, 1, 10, "No contribuir al acoso y pedir ayuda protege a la persona afectada sin aumentar el conflicto.", true));
        c.agregarActividad(new SeleccionUnica(4, "¿Qué debes hacer antes de reenviar una noticia?", new String[]{"Compartirla porque es popular", "Cambiar su título", "Verificar la fuente y la información"}, 2, 10, "Comprobar fuentes ayuda a evitar la difusión de desinformación.", false));
        capitulos.add(c);
    }
}
