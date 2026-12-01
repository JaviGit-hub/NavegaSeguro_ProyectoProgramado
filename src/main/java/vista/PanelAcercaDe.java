package vista;

import javax.swing.*;

public class PanelAcercaDe extends JPanel {
    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public PanelAcercaDe() {
        initComponents();
    }

    public PanelAcercaDe(Runnable menu) {
        this();
        btnMenu.addActionListener(e -> menu.run());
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
        txtAyuda = new javax.swing.JTextArea();
        btnMenu = new javax.swing.JButton();

        setBackground(new java.awt.Color(239, 244, 248));

        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));
        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblTitulo.setText("Ayuda y créditos");

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblSubtitulo.setText("Información sobre el libro interactivo.");

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        txtAyuda.setEditable(false);
        txtAyuda.setBackground(new java.awt.Color(255, 255, 255));
        txtAyuda.setColumns(24);
        txtAyuda.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtAyuda.setForeground(new java.awt.Color(22, 45, 65));
        txtAyuda.setLineWrap(true);
        txtAyuda.setRows(15);
        txtAyuda.setText("CÓMO USAR EL LIBRO\n1. Abre un capítulo y lee sus secciones.\n2. Selecciona una opción y comprueba tu respuesta.\n3. Lee la explicación y continúa.\n4. Consulta Mi progreso y resultados.\n5. Reinicia el avance para comenzar un nuevo intento.\nEl temporizador mide el tiempo de reflexión; no limita tus respuestas.\n\nCRÉDITOS\nJavier Martínez Torres\nUniversidad de Costa Rica · Sede Regional del Pacífico\nTM-2100 Fundamentos de Programación\nIlustraciones originales creadas para este proyecto.\nEl avance se conserva solo mientras la aplicación esté abierta.");
        txtAyuda.setWrapStyleWord(true);

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(txtAyuda, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(txtAyuda, javax.swing.GroupLayout.PREFERRED_SIZE, 353, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 30, Short.MAX_VALUE))
        );

        scrollContenido.setViewportView(panelContenido);

        btnMenu.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(22, 45, 65));
        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconMenu.png"))); // NOI18N
        btnMenu.setBorder(null);
        btnMenu.setContentAreaFilled(false);
        btnMenu.setFocusPainted(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollContenido, 0, 670, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMarca)
                            .addComponent(lblTitulo)
                            .addComponent(lblSubtitulo)
                            .addComponent(btnMenu))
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
                .addComponent(scrollContenido, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnMenu)
                .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMenu;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JScrollPane scrollContenido;
    private javax.swing.JTextArea txtAyuda;
    // End of variables declaration//GEN-END:variables
}
