package vista;

import javax.swing.*;

public class PanelContenido extends JPanel {
    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public PanelContenido() {
        initComponents();
    }

    public PanelContenido(String titulo, String objetivo, String seccion, String texto, String ejemplo, String consejo, int numero, int total, ImageIcon icono, Runnable anterior, Runnable siguiente, Runnable actividad, Runnable resultados, Runnable capitulos, Runnable menu) {
        this();
        lblTitulo.setText(titulo);
        lblSubtitulo.setText("Sección " + numero + " de " + total + "  |  " + seccion);
        txtObjetivo.setText(objetivo);
        txtContenido.setText(texto);
        txtEjemplo.setText(ejemplo);
        txtConsejo.setText(consejo);
        lblImagen.setIcon(icono);
        lblImagen.setText(icono == null ? "Ilustración no disponible" : "");
        btnAnterior.setEnabled(numero > 1);
        btnSiguiente.setEnabled(numero < total);
        btnMenu.addActionListener(e -> menu.run());
        btnCapitulos.addActionListener(e -> capitulos.run());
        btnAnterior.addActionListener(e -> anterior.run());
        btnSiguiente.addActionListener(e -> siguiente.run());
        btnActividad.addActionListener(e -> actividad.run());
        btnResultados.addActionListener(e -> resultados.run());
    }

    /** Código generado para el formulario. Modificar desde la pestaña Design. */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblMarca = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        scrollContenido = new javax.swing.JScrollPane();
        panelContenido = new javax.swing.JPanel();
        lblObjetivo = new javax.swing.JLabel();
        txtObjetivo = new javax.swing.JTextArea();
        lblImagen = new javax.swing.JLabel();
        txtContenido = new javax.swing.JTextArea();
        lblEjemplo = new javax.swing.JLabel();
        txtEjemplo = new javax.swing.JTextArea();
        lblConsejo = new javax.swing.JLabel();
        txtConsejo = new javax.swing.JTextArea();
        btnResultados = new javax.swing.JButton();
        btnMenu = new javax.swing.JButton();
        btnCapitulos = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();
        btnActividad = new javax.swing.JButton();

        setBackground(new java.awt.Color(239, 244, 248));

        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");
        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));

        lblTitulo.setText("Título del capítulo");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));

        lblSubtitulo.setText("Sección 1 de 2  |  Título de la sección");
        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        lblObjetivo.setText("OBJETIVO DE APRENDIZAJE");
        lblObjetivo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblObjetivo.setForeground(new java.awt.Color(22, 45, 65));

        txtObjetivo.setText("Objetivo de aprendizaje");
        txtObjetivo.setEditable(false);
        txtObjetivo.setLineWrap(true);
        txtObjetivo.setWrapStyleWord(true);
        txtObjetivo.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtObjetivo.setForeground(new java.awt.Color(22, 45, 65));
        txtObjetivo.setBackground(new java.awt.Color(255, 255, 255));
        txtObjetivo.setRows(2);
        txtObjetivo.setColumns(24);

        lblImagen.setText("Ilustración no disponible");
        lblImagen.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblImagen.setForeground(new java.awt.Color(22, 45, 65));

        txtContenido.setText("Contenido de la sección");
        txtContenido.setEditable(false);
        txtContenido.setLineWrap(true);
        txtContenido.setWrapStyleWord(true);
        txtContenido.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtContenido.setForeground(new java.awt.Color(22, 45, 65));
        txtContenido.setBackground(new java.awt.Color(255, 255, 255));
        txtContenido.setRows(6);
        txtContenido.setColumns(24);

        lblEjemplo.setText("EJEMPLO");
        lblEjemplo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblEjemplo.setForeground(new java.awt.Color(22, 45, 65));

        txtEjemplo.setText("Ejemplo de la sección");
        txtEjemplo.setEditable(false);
        txtEjemplo.setLineWrap(true);
        txtEjemplo.setWrapStyleWord(true);
        txtEjemplo.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtEjemplo.setForeground(new java.awt.Color(22, 45, 65));
        txtEjemplo.setBackground(new java.awt.Color(255, 255, 255));
        txtEjemplo.setRows(2);
        txtEjemplo.setColumns(24);

        lblConsejo.setText("CONSEJO");
        lblConsejo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblConsejo.setForeground(new java.awt.Color(22, 45, 65));

        txtConsejo.setText("Consejo de la sección");
        txtConsejo.setEditable(false);
        txtConsejo.setLineWrap(true);
        txtConsejo.setWrapStyleWord(true);
        txtConsejo.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtConsejo.setForeground(new java.awt.Color(22, 45, 65));
        txtConsejo.setBackground(new java.awt.Color(255, 255, 255));
        txtConsejo.setRows(2);
        txtConsejo.setColumns(24);

        btnResultados.setText("Resultados del capítulo");
        btnResultados.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnResultados.setForeground(new java.awt.Color(22, 45, 65));
        btnResultados.setFocusPainted(false);

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblObjetivo)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(txtObjetivo, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtContenido, 0, 480, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblEjemplo)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(txtEjemplo, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblConsejo)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(txtConsejo, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnResultados)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblObjetivo))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblImagen)
                    .addComponent(txtContenido, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEjemplo))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtEjemplo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblConsejo))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtConsejo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        scrollContenido.setViewportView(panelContenido);

        btnMenu.setText("Menú");
        btnMenu.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(22, 45, 65));
        btnMenu.setFocusPainted(false);

        btnCapitulos.setText("Capítulos");
        btnCapitulos.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulos.setForeground(new java.awt.Color(22, 45, 65));
        btnCapitulos.setFocusPainted(false);

        btnAnterior.setText("Anterior");
        btnAnterior.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnAnterior.setForeground(new java.awt.Color(22, 45, 65));
        btnAnterior.setFocusPainted(false);

        btnSiguiente.setText("Siguiente");
        btnSiguiente.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnSiguiente.setForeground(new java.awt.Color(22, 45, 65));
        btnSiguiente.setFocusPainted(false);

        btnActividad.setText("Ir a actividades");
        btnActividad.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnActividad.setForeground(new java.awt.Color(255, 255, 255));
        btnActividad.setBackground(new java.awt.Color(19, 92, 113));
        btnActividad.setFocusPainted(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblMarca)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSubtitulo)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(scrollContenido, 0, 670, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnMenu)
                        .addGap(12, 12, 12)
                        .addComponent(btnCapitulos)
                        .addGap(12, 12, 12)
                        .addComponent(btnAnterior)
                        .addGap(12, 12, 12)
                        .addComponent(btnSiguiente)
                        .addGap(12, 12, 12)
                        .addComponent(btnActividad)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMarca))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSubtitulo))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollContenido, 0, 420, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCapitulos, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnterior, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActividad, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActividad;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnCapitulos;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnResultados;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JLabel lblConsejo;
    private javax.swing.JLabel lblEjemplo;
    private javax.swing.JLabel lblImagen;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblObjetivo;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JScrollPane scrollContenido;
    private javax.swing.JTextArea txtConsejo;
    private javax.swing.JTextArea txtContenido;
    private javax.swing.JTextArea txtEjemplo;
    private javax.swing.JTextArea txtObjetivo;
    // End of variables declaration//GEN-END:variables
}
