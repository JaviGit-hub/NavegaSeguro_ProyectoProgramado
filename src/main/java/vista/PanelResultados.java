package vista;

import javax.swing.*;

public class PanelResultados extends JPanel {
    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public PanelResultados() {
        initComponents();
    }

    public PanelResultados(String titulo, int respondidas, int total, int correctas, int errores, int puntos, int maximo, int rendimiento, int avance, String detalle, Runnable capitulos, Runnable menu, Runnable siguiente, Runnable reiniciar) {
        this();
        lblTitulo.setText(titulo);
        lblRendimiento.setText(rendimiento + "% de aciertos");
        lblResumen.setText("Respondidas: " + respondidas + " de " + total + "   |   Aciertos: " + correctas + "   |   Errores: " + errores);
        lblPuntos.setText("Puntaje: " + puntos + " de " + maximo + " puntos");
        barra.setValue(avance);
        txtDetalle.setText(detalle);
        btnSiguiente.setEnabled(siguiente != null);
        if (siguiente != null) btnSiguiente.addActionListener(e -> siguiente.run());
        btnMenu.addActionListener(e -> menu.run());
        btnCapitulos.addActionListener(e -> capitulos.run());
        btnReiniciar.addActionListener(e -> reiniciar.run());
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
        lblRendimiento = new javax.swing.JLabel();
        lblResumen = new javax.swing.JLabel();
        lblPuntos = new javax.swing.JLabel();
        lblAvance = new javax.swing.JLabel();
        barra = new javax.swing.JProgressBar();
        txtDetalle = new javax.swing.JTextArea();
        btnMenu = new javax.swing.JButton();
        btnCapitulos = new javax.swing.JButton();
        btnReiniciar = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();

        setBackground(new java.awt.Color(239, 244, 248));

        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));
        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblTitulo.setText("Resultados generales");

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblSubtitulo.setText("Resultados de la sesión actual.");

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        lblRendimiento.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblRendimiento.setForeground(new java.awt.Color(22, 45, 65));
        lblRendimiento.setText("0% de aciertos");

        lblResumen.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblResumen.setForeground(new java.awt.Color(22, 45, 65));
        lblResumen.setText("Respondidas: 0 de 20   |   Aciertos: 0   |   Errores: 0");

        lblPuntos.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblPuntos.setForeground(new java.awt.Color(22, 45, 65));
        lblPuntos.setText("Puntaje: 0 de 200 puntos");

        lblAvance.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblAvance.setForeground(new java.awt.Color(22, 45, 65));
        lblAvance.setText("Avance general");

        barra.setForeground(new java.awt.Color(18, 109, 78));
        barra.setStringPainted(true);

        txtDetalle.setEditable(false);
        txtDetalle.setBackground(new java.awt.Color(255, 255, 255));
        txtDetalle.setColumns(24);
        txtDetalle.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtDetalle.setForeground(new java.awt.Color(22, 45, 65));
        txtDetalle.setLineWrap(true);
        txtDetalle.setRows(7);
        txtDetalle.setText("DETALLE DE ACTIVIDADES");
        txtDetalle.setWrapStyleWord(true);

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblRendimiento)
                            .addComponent(lblResumen)
                            .addComponent(lblPuntos)
                            .addComponent(lblAvance))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(barra, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelContenidoLayout.createSequentialGroup()
                                .addComponent(txtDetalle, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(308, 308, 308)))
                        .addGap(184, 184, 184))))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblRendimiento)
                .addGap(8, 8, 8)
                .addComponent(lblResumen)
                .addGap(8, 8, 8)
                .addComponent(lblPuntos)
                .addGap(8, 8, 8)
                .addComponent(lblAvance)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(barra, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(txtDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 55, Short.MAX_VALUE))
        );

        scrollContenido.setViewportView(panelContenido);

        btnMenu.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(22, 45, 65));
        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconMenu.png"))); // NOI18N
        btnMenu.setBorder(null);
        btnMenu.setBorderPainted(false);
        btnMenu.setContentAreaFilled(false);
        btnMenu.setFocusPainted(false);

        btnCapitulos.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulos.setForeground(new java.awt.Color(22, 45, 65));
        btnCapitulos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconCapitulos.png"))); // NOI18N
        btnCapitulos.setBorder(null);
        btnCapitulos.setContentAreaFilled(false);
        btnCapitulos.setDefaultCapable(false);
        btnCapitulos.setFocusPainted(false);

        btnReiniciar.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnReiniciar.setForeground(new java.awt.Color(22, 45, 65));
        btnReiniciar.setText("Nuevo intento");
        btnReiniciar.setFocusPainted(false);

        btnSiguiente.setBackground(new java.awt.Color(19, 92, 113));
        btnSiguiente.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnSiguiente.setForeground(new java.awt.Color(255, 255, 255));
        btnSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconSiguiente.png"))); // NOI18N
        btnSiguiente.setBorder(null);
        btnSiguiente.setBorderPainted(false);
        btnSiguiente.setContentAreaFilled(false);
        btnSiguiente.setFocusPainted(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scrollContenido, 0, 962, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblMarca)
                                    .addComponent(lblTitulo)
                                    .addComponent(lblSubtitulo))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(24, 24, 24))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnMenu)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCapitulos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnReiniciar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSiguiente)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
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
                .addComponent(scrollContenido, 0, 366, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulos, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReiniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(51, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar barra;
    private javax.swing.JButton btnCapitulos;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JLabel lblAvance;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblPuntos;
    private javax.swing.JLabel lblRendimiento;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JScrollPane scrollContenido;
    private javax.swing.JTextArea txtDetalle;
    // End of variables declaration//GEN-END:variables
}
