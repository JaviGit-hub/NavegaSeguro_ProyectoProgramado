package vista;

import javax.swing.*;

public class PanelRetroalimentacion extends JPanel {

    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public PanelRetroalimentacion() {
        initComponents();
    }

    public PanelRetroalimentacion(boolean correcta, String pregunta, String elegida, String esperada, String explicacion, int puntos, int maximo, Runnable revisar, Runnable continuar, Runnable menu) {
        this();
        lblTitulo.setText(correcta ? "¡Respuesta correcta!" : "Respuesta incorrecta");
        lblEstado.setText(correcta ? "¡Bien hecho!" : "Veamos la mejor opción");
        if (correcta) {
            lblEstado.setForeground(new java.awt.Color(18, 109, 78));
        } else {
            lblEstado.setForeground(new java.awt.Color(158, 48, 49));
        }
        txtPregunta.setText(pregunta);
        lblElegida.setText("Tu respuesta: " + elegida);
        lblEsperada.setText("Respuesta correcta: " + esperada);
        txtExplicacion.setText(explicacion);
        lblPuntos.setText(puntos + " / " + maximo + " puntos");
        btnMenu.addActionListener(e -> menu.run());
        btnRevisar.addActionListener(e -> revisar.run());
        btnContinuar.addActionListener(e -> continuar.run());
    }

    /**
     * Código generado para el formulario. Modificar desde la pestaña Design.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblMarca = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        scrollContenido = new javax.swing.JScrollPane();
        panelContenido = new javax.swing.JPanel();
        lblEstado = new javax.swing.JLabel();
        txtPregunta = new javax.swing.JTextArea();
        lblElegida = new javax.swing.JLabel();
        lblEsperada = new javax.swing.JLabel();
        txtExplicacion = new javax.swing.JTextArea();
        lblPuntos = new javax.swing.JLabel();
        btnMenu = new javax.swing.JButton();
        btnRevisar = new javax.swing.JButton();
        btnContinuar = new javax.swing.JButton();

        setBackground(new java.awt.Color(239, 244, 248));

        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");
        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));

        lblTitulo.setText("¡Respuesta correcta!");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));

        lblSubtitulo.setText("Cada decisión es una oportunidad para aprender.");
        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        lblEstado.setText("¡Bien hecho!");
        lblEstado.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblEstado.setForeground(new java.awt.Color(18, 109, 78));

        txtPregunta.setText("Enunciado de la actividad");
        txtPregunta.setEditable(false);
        txtPregunta.setLineWrap(true);
        txtPregunta.setWrapStyleWord(true);
        txtPregunta.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtPregunta.setForeground(new java.awt.Color(22, 45, 65));
        txtPregunta.setBackground(new java.awt.Color(255, 255, 255));
        txtPregunta.setRows(2);
        txtPregunta.setColumns(24);

        lblElegida.setText("Tu respuesta: opción elegida");
        lblElegida.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblElegida.setForeground(new java.awt.Color(22, 45, 65));

        lblEsperada.setText("Respuesta correcta: opción esperada");
        lblEsperada.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblEsperada.setForeground(new java.awt.Color(22, 45, 65));

        txtExplicacion.setText("Explicación educativa");
        txtExplicacion.setEditable(false);
        txtExplicacion.setLineWrap(true);
        txtExplicacion.setWrapStyleWord(true);
        txtExplicacion.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtExplicacion.setForeground(new java.awt.Color(22, 45, 65));
        txtExplicacion.setBackground(new java.awt.Color(255, 255, 255));
        txtExplicacion.setRows(3);
        txtExplicacion.setColumns(24);

        lblPuntos.setText("10 / 10 puntos");
        lblPuntos.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblPuntos.setForeground(new java.awt.Color(22, 45, 65));

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblEstado)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(txtPregunta, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblElegida)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblEsperada)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(txtExplicacion, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblPuntos)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEstado))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPregunta, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblElegida))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEsperada))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtExplicacion, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPuntos))
                .addGap(0, 0, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        scrollContenido.setViewportView(panelContenido);

        btnMenu.setText("Menú");
        btnMenu.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(22, 45, 65));
        btnMenu.setFocusPainted(false);

        btnRevisar.setText("Revisar contenido");
        btnRevisar.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnRevisar.setForeground(new java.awt.Color(22, 45, 65));
        btnRevisar.setFocusPainted(false);

        btnContinuar.setText("Continuar");
        btnContinuar.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnContinuar.setForeground(new java.awt.Color(255, 255, 255));
        btnContinuar.setBackground(new java.awt.Color(19, 92, 113));
        btnContinuar.setFocusPainted(false);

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
                        .addComponent(btnRevisar)
                        .addGap(12, 12, 12)
                        .addComponent(btnContinuar)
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
                    .addComponent(btnRevisar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnContinuar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnContinuar;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnRevisar;
    private javax.swing.JLabel lblElegida;
    private javax.swing.JLabel lblEsperada;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblPuntos;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JScrollPane scrollContenido;
    private javax.swing.JTextArea txtExplicacion;
    private javax.swing.JTextArea txtPregunta;
    // End of variables declaration//GEN-END:variables
}
