package vista;

import javax.swing.*;

public class PanelMenu extends JPanel {
    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public PanelMenu() {
        initComponents();
    }

    public PanelMenu(int avance, int respondidas, int total, Runnable capitulos, Runnable actividades, Runnable resultados, Runnable reiniciar, Runnable ayuda, Runnable inicio, Runnable salir) {
        this();
        lblProgreso.setText("Tu progreso: " + avance + "%");
        barra.setValue(avance);
        lblRespondidas.setText(respondidas + " de " + total + " actividades respondidas");
        btnCapitulos.addActionListener(e -> capitulos.run());
        btnActividades.addActionListener(e -> actividades.run());
        btnResultados.addActionListener(e -> resultados.run());
        btnReiniciar.addActionListener(e -> reiniciar.run());
        btnAyuda.addActionListener(e -> ayuda.run());
        btnInicio.addActionListener(e -> inicio.run());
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
        lblProgreso = new javax.swing.JLabel();
        barra = new javax.swing.JProgressBar();
        lblRespondidas = new javax.swing.JLabel();
        btnCapitulos = new javax.swing.JButton();
        btnActividades = new javax.swing.JButton();
        btnResultados = new javax.swing.JButton();
        btnReiniciar = new javax.swing.JButton();
        btnAyuda = new javax.swing.JButton();
        btnInicio = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setBackground(new java.awt.Color(239, 244, 248));

        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));
        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblTitulo.setText("Menú principal");

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));
        lblSubtitulo.setText("Elige cómo continuar tu recorrido.");

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        lblProgreso.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblProgreso.setForeground(new java.awt.Color(22, 45, 65));
        lblProgreso.setText("Tu progreso: 0%");

        barra.setForeground(new java.awt.Color(18, 109, 78));
        barra.setStringPainted(true);

        lblRespondidas.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblRespondidas.setForeground(new java.awt.Color(22, 45, 65));
        lblRespondidas.setText("0 de 20 actividades respondidas");

        btnCapitulos.setBackground(new java.awt.Color(19, 92, 113));
        btnCapitulos.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulos.setForeground(new java.awt.Color(255, 255, 255));
        btnCapitulos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconCapitulos.png"))); // NOI18N
        btnCapitulos.setBorder(null);
        btnCapitulos.setBorderPainted(false);
        btnCapitulos.setContentAreaFilled(false);
        btnCapitulos.setFocusPainted(false);

        btnActividades.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnActividades.setForeground(new java.awt.Color(22, 45, 65));
        btnActividades.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconContinuar.png"))); // NOI18N
        btnActividades.setBorder(null);
        btnActividades.setBorderPainted(false);
        btnActividades.setContentAreaFilled(false);
        btnActividades.setFocusPainted(false);
        btnActividades.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        btnResultados.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnResultados.setForeground(new java.awt.Color(22, 45, 65));
        btnResultados.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconProgreso.png"))); // NOI18N
        btnResultados.setBorder(null);
        btnResultados.setBorderPainted(false);
        btnResultados.setContentAreaFilled(false);
        btnResultados.setFocusPainted(false);
        btnResultados.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        btnReiniciar.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnReiniciar.setForeground(new java.awt.Color(22, 45, 65));
        btnReiniciar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconReiniciar.png"))); // NOI18N
        btnReiniciar.setBorder(null);
        btnReiniciar.setBorderPainted(false);
        btnReiniciar.setContentAreaFilled(false);
        btnReiniciar.setFocusPainted(false);
        btnReiniciar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnReiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReiniciarActionPerformed(evt);
            }
        });

        btnAyuda.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnAyuda.setForeground(new java.awt.Color(22, 45, 65));
        btnAyuda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/buttoms/iconAyudaCreditos.png"))); // NOI18N
        btnAyuda.setBorder(null);
        btnAyuda.setBorderPainted(false);
        btnAyuda.setContentAreaFilled(false);
        btnAyuda.setFocusPainted(false);
        btnAyuda.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(barra, 0, 0, Short.MAX_VALUE)
                        .addGap(16, 16, 16))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblProgreso)
                            .addComponent(lblRespondidas))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAyuda, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelContenidoLayout.createSequentialGroup()
                                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnCapitulos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnResultados, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnActividades, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnReiniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 197, Short.MAX_VALUE))))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblProgreso)
                .addGap(8, 8, 8)
                .addComponent(barra, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblRespondidas)
                        .addGap(26, 26, 26)
                        .addComponent(btnCapitulos, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnActividades, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReiniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnAyuda, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(170, Short.MAX_VALUE))
        );

        scrollContenido.setViewportView(panelContenido);

        btnInicio.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnInicio.setForeground(new java.awt.Color(22, 45, 65));
        btnInicio.setText("INICIO");
        btnInicio.setFocusPainted(false);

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
                    .addComponent(scrollContenido, 0, 670, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMarca)
                            .addComponent(lblTitulo)
                            .addComponent(lblSubtitulo)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(scrollContenido, 0, 470, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        btnInicio.getAccessibleContext().setAccessibleName("I");
    }// </editor-fold>//GEN-END:initComponents

    private void btnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnReiniciarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar barra;
    private javax.swing.JButton btnActividades;
    private javax.swing.JButton btnAyuda;
    private javax.swing.JButton btnCapitulos;
    private javax.swing.JButton btnInicio;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnResultados;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblProgreso;
    private javax.swing.JLabel lblRespondidas;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JScrollPane scrollContenido;
    // End of variables declaration//GEN-END:variables
}
