package vista;

import javax.swing.*;

public class PanelInicio extends JPanel {
    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public PanelInicio() {
        initComponents();
    }

    public PanelInicio(ImageIcon icono, Runnable iniciar, Runnable salir) {
        this();
        lblImagen.setIcon(icono);
        lblImagen.setText(icono == null ? "Ilustración no disponible" : "");
        btnIniciar.addActionListener(e -> iniciar.run());
        btnSalir.addActionListener(e -> salir.run());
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
        lblImagen = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextArea();
        btnIniciar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setBackground(new java.awt.Color(239, 244, 248));

        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));
        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblTitulo.setText("Aprende a protegerte");

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblSubtitulo.setText("Un libro interactivo para navegar con confianza en el mundo digital.");

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        lblImagen.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblImagen.setForeground(new java.awt.Color(22, 45, 65));
        lblImagen.setText("Ilustración no disponible");

        lblNombre.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(22, 45, 65));
        lblNombre.setText("Navega Seguro");

        txtDescripcion.setEditable(false);
        txtDescripcion.setBackground(new java.awt.Color(255, 255, 255));
        txtDescripcion.setColumns(24);
        txtDescripcion.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtDescripcion.setForeground(new java.awt.Color(22, 45, 65));
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(3);
        txtDescripcion.setText("Cinco capítulos, decisiones cotidianas y actividades para poner a prueba tus conocimientos. Aprende a proteger tus cuentas, tus datos y tu convivencia digital.");
        txtDescripcion.setWrapStyleWord(true);

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDescripcion, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblImagen)
                            .addComponent(lblNombre))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblImagen)
                .addGap(8, 8, 8)
                .addComponent(lblNombre)
                .addGap(8, 8, 8)
                .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 233, Short.MAX_VALUE))
        );

        scrollContenido.setViewportView(panelContenido);

        btnIniciar.setBackground(new java.awt.Color(19, 92, 113));
        btnIniciar.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnIniciar.setForeground(new java.awt.Color(255, 255, 255));
        btnIniciar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconIniciar.png"))); // NOI18N
        btnIniciar.setBorder(null);
        btnIniciar.setBorderPainted(false);
        btnIniciar.setContentAreaFilled(false);
        btnIniciar.setFocusPainted(false);

        btnSalir.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(22, 45, 65));
        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconSalir.png"))); // NOI18N
        btnSalir.setBorder(null);
        btnSalir.setBorderPainted(false);
        btnSalir.setContentAreaFilled(false);
        btnSalir.setFocusPainted(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollContenido, 0, 649, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMarca)
                            .addComponent(lblTitulo)
                            .addComponent(lblSubtitulo)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnIniciar)
                                .addGap(18, 18, 18)
                                .addComponent(btnSalir)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblMarca)
                .addGap(12, 12, 12)
                .addComponent(lblTitulo)
                .addGap(12, 12, 12)
                .addComponent(lblSubtitulo)
                .addGap(12, 12, 12)
                .addComponent(scrollContenido, 0, 396, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnIniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(0, 20, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel lblImagen;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JScrollPane scrollContenido;
    private javax.swing.JTextArea txtDescripcion;
    // End of variables declaration//GEN-END:variables
}
