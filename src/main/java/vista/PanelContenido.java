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

        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));
        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblTitulo.setText("Título del capítulo");

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblSubtitulo.setText("Sección 1 de 2  |  Título de la sección");

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        lblObjetivo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblObjetivo.setForeground(new java.awt.Color(22, 45, 65));
        lblObjetivo.setText("OBJETIVO DE APRENDIZAJE");

        txtObjetivo.setEditable(false);
        txtObjetivo.setBackground(new java.awt.Color(255, 255, 255));
        txtObjetivo.setColumns(24);
        txtObjetivo.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtObjetivo.setForeground(new java.awt.Color(22, 45, 65));
        txtObjetivo.setLineWrap(true);
        txtObjetivo.setRows(2);
        txtObjetivo.setText("Objetivo de aprendizaje");
        txtObjetivo.setWrapStyleWord(true);

        lblImagen.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblImagen.setForeground(new java.awt.Color(22, 45, 65));
        lblImagen.setText("Ilustración no disponible");

        txtContenido.setEditable(false);
        txtContenido.setBackground(new java.awt.Color(255, 255, 255));
        txtContenido.setColumns(24);
        txtContenido.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtContenido.setForeground(new java.awt.Color(22, 45, 65));
        txtContenido.setLineWrap(true);
        txtContenido.setRows(6);
        txtContenido.setText("Contenido de la sección");
        txtContenido.setWrapStyleWord(true);

        lblEjemplo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblEjemplo.setForeground(new java.awt.Color(22, 45, 65));
        lblEjemplo.setText("EJEMPLO");

        txtEjemplo.setEditable(false);
        txtEjemplo.setBackground(new java.awt.Color(255, 255, 255));
        txtEjemplo.setColumns(24);
        txtEjemplo.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtEjemplo.setForeground(new java.awt.Color(22, 45, 65));
        txtEjemplo.setLineWrap(true);
        txtEjemplo.setRows(2);
        txtEjemplo.setText("Ejemplo de la sección");
        txtEjemplo.setWrapStyleWord(true);

        lblConsejo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblConsejo.setForeground(new java.awt.Color(22, 45, 65));
        lblConsejo.setText("CONSEJO");

        txtConsejo.setEditable(false);
        txtConsejo.setBackground(new java.awt.Color(255, 255, 255));
        txtConsejo.setColumns(24);
        txtConsejo.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtConsejo.setForeground(new java.awt.Color(22, 45, 65));
        txtConsejo.setLineWrap(true);
        txtConsejo.setRows(2);
        txtConsejo.setText("Consejo de la sección");
        txtConsejo.setWrapStyleWord(true);

        btnResultados.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnResultados.setForeground(new java.awt.Color(22, 45, 65));
        btnResultados.setText("Resultados del capítulo");
        btnResultados.setFocusPainted(false);

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtObjetivo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(txtContenido, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(txtEjemplo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtConsejo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblObjetivo)
                            .addComponent(lblEjemplo)
                            .addComponent(lblConsejo)
                            .addComponent(btnResultados))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblObjetivo)
                .addGap(8, 8, 8)
                .addComponent(txtObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblImagen)
                    .addComponent(txtContenido, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(lblEjemplo)
                .addGap(8, 8, 8)
                .addComponent(txtEjemplo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblConsejo)
                .addGap(8, 8, 8)
                .addComponent(txtConsejo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 16, Short.MAX_VALUE))
        );

        scrollContenido.setViewportView(panelContenido);

        btnMenu.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(22, 45, 65));
        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconMenu.png"))); // NOI18N
        btnMenu.setToolTipText("");
        btnMenu.setBorder(null);
        btnMenu.setBorderPainted(false);
        btnMenu.setContentAreaFilled(false);
        btnMenu.setFocusPainted(false);

        btnCapitulos.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulos.setForeground(new java.awt.Color(22, 45, 65));
        btnCapitulos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconCapitulos.png"))); // NOI18N
        btnCapitulos.setBorder(null);
        btnCapitulos.setBorderPainted(false);
        btnCapitulos.setContentAreaFilled(false);
        btnCapitulos.setFocusPainted(false);

        btnAnterior.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnAnterior.setForeground(new java.awt.Color(22, 45, 65));
        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconAnterior.png"))); // NOI18N
        btnAnterior.setBorderPainted(false);
        btnAnterior.setContentAreaFilled(false);
        btnAnterior.setFocusPainted(false);

        btnSiguiente.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnSiguiente.setForeground(new java.awt.Color(22, 45, 65));
        btnSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconSiguiente.png"))); // NOI18N
        btnSiguiente.setBorder(null);
        btnSiguiente.setBorderPainted(false);
        btnSiguiente.setContentAreaFilled(false);
        btnSiguiente.setFocusPainted(false);

        btnActividad.setBackground(new java.awt.Color(19, 92, 113));
        btnActividad.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnActividad.setForeground(new java.awt.Color(255, 255, 255));
        btnActividad.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconActividad.png"))); // NOI18N
        btnActividad.setBorder(null);
        btnActividad.setBorderPainted(false);
        btnActividad.setContentAreaFilled(false);
        btnActividad.setFocusPainted(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scrollContenido, 0, 1304, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblMarca)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnMenu)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnCapitulos)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnAnterior)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnSiguiente)))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(24, 24, 24))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTitulo)
                            .addComponent(lblSubtitulo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnActividad)
                        .addGap(349, 349, 349))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblMarca)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addGap(12, 12, 12)
                        .addComponent(lblSubtitulo))
                    .addComponent(btnActividad, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(scrollContenido, 0, 420, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulos, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnterior, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12))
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
