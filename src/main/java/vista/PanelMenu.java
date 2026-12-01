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

        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");
        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));

        lblTitulo.setText("Menú principal");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));

        lblSubtitulo.setText("Elige cómo continuar tu recorrido.");
        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        lblProgreso.setText("Tu progreso: 0%");
        lblProgreso.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblProgreso.setForeground(new java.awt.Color(22, 45, 65));

        barra.setStringPainted(true);
        barra.setForeground(new java.awt.Color(18, 109, 78));

        lblRespondidas.setText("0 de 20 actividades respondidas");
        lblRespondidas.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblRespondidas.setForeground(new java.awt.Color(22, 45, 65));

        btnCapitulos.setText("Ver capítulos");
        btnCapitulos.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulos.setForeground(new java.awt.Color(255, 255, 255));
        btnCapitulos.setBackground(new java.awt.Color(19, 92, 113));
        btnCapitulos.setFocusPainted(false);

        btnActividades.setText("Continuar actividades");
        btnActividades.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnActividades.setForeground(new java.awt.Color(22, 45, 65));
        btnActividades.setFocusPainted(false);

        btnResultados.setText("Mi progreso y resultados");
        btnResultados.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnResultados.setForeground(new java.awt.Color(22, 45, 65));
        btnResultados.setFocusPainted(false);

        btnReiniciar.setText("Reiniciar avance");
        btnReiniciar.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnReiniciar.setForeground(new java.awt.Color(22, 45, 65));
        btnReiniciar.setFocusPainted(false);

        btnAyuda.setText("Ayuda y créditos");
        btnAyuda.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnAyuda.setForeground(new java.awt.Color(22, 45, 65));
        btnAyuda.setFocusPainted(false);

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblProgreso)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(barra, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(lblRespondidas)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnCapitulos)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnActividades)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnResultados)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnReiniciar)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnAyuda)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblProgreso))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barra, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRespondidas))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulos, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnActividades, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnReiniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAyuda, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        scrollContenido.setViewportView(panelContenido);

        btnInicio.setText("Presentación");
        btnInicio.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnInicio.setForeground(new java.awt.Color(22, 45, 65));
        btnInicio.setFocusPainted(false);

        btnSalir.setText("Salir");
        btnSalir.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(22, 45, 65));
        btnSalir.setFocusPainted(false);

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
                        .addComponent(btnInicio)
                        .addGap(12, 12, 12)
                        .addComponent(btnSalir)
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
                    .addComponent(btnInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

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
