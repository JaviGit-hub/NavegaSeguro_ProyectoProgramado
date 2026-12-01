package vista;

import javax.swing.*;
import java.util.function.IntConsumer;
public class PanelActividad extends JPanel {
    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public PanelActividad() {
        initComponents();
    }

    public PanelActividad(String capitulo, int numero, int total, String instrucciones, String pregunta, String[] textos, boolean cronometrada, IntConsumer comprobar, Runnable revisar, Runnable menu) {
        this();
        lblTitulo.setText("Actividad " + numero + " de " + total);
        lblSubtitulo.setText(capitulo + "  |  " + instrucciones);
        reloj.setVisible(cronometrada);
        txtPregunta.setText(pregunta);
        JRadioButton[] radios = {radio1, radio2, radio3, radio4};
        opciones = new JRadioButton[textos.length];
        ButtonGroup grupo = new ButtonGroup();
        for (int i = 0; i < radios.length; i++) {
            radios[i].setVisible(i < textos.length);
        }
        panelExtras.setLayout(new java.awt.GridLayout(0, 1, 0, 8));
        for (int i = 0; i < textos.length; i++) {
            if (i < radios.length) {
                opciones[i] = radios[i];
            } else {
                opciones[i] = new JRadioButton();
                panelExtras.add(opciones[i]);
            }
            opciones[i].setText(textos[i]);
            grupo.add(opciones[i]);
        }
        panelExtras.setVisible(textos.length > radios.length);
        btnMenu.addActionListener(e -> menu.run());
        btnRevisar.addActionListener(e -> revisar.run());
        btnComprobar.addActionListener(e -> comprobar.accept(seleccion()));
    }
    private JRadioButton[] opciones = new JRadioButton[0];

    public int seleccion() {
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].isSelected()) return i;
        }
        return -1;
    }

    public void mostrarTiempo(int segundos) {
        reloj.setText(String.format("Tiempo de reflexión: %02d:%02d (sin límite)", segundos / 60, segundos % 60));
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
        reloj = new javax.swing.JLabel();
        txtPregunta = new javax.swing.JTextArea();
        radio1 = new javax.swing.JRadioButton();
        radio2 = new javax.swing.JRadioButton();
        radio3 = new javax.swing.JRadioButton();
        radio4 = new javax.swing.JRadioButton();
        panelExtras = new javax.swing.JPanel();
        btnMenu = new javax.swing.JButton();
        btnRevisar = new javax.swing.JButton();
        btnComprobar = new javax.swing.JButton();

        setBackground(new java.awt.Color(239, 244, 248));

        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");
        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));

        lblTitulo.setText("Actividad 1 de 4");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));

        lblSubtitulo.setText("Capítulo  |  Instrucciones");
        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        reloj.setText("Tiempo de reflexión: 00:00 (sin límite)");
        reloj.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        reloj.setForeground(new java.awt.Color(22, 45, 65));

        txtPregunta.setText("Enunciado de la actividad");
        txtPregunta.setEditable(false);
        txtPregunta.setLineWrap(true);
        txtPregunta.setWrapStyleWord(true);
        txtPregunta.setFont(new java.awt.Font("SansSerif", 0, 17)); // NOI18N
        txtPregunta.setForeground(new java.awt.Color(22, 45, 65));
        txtPregunta.setBackground(new java.awt.Color(255, 255, 255));
        txtPregunta.setRows(3);
        txtPregunta.setColumns(24);

        radio1.setText("Opción 1");
        radio1.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        radio1.setForeground(new java.awt.Color(22, 45, 65));

        radio2.setText("Opción 2");
        radio2.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        radio2.setForeground(new java.awt.Color(22, 45, 65));

        radio3.setText("Opción 3");
        radio3.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        radio3.setForeground(new java.awt.Color(22, 45, 65));

        radio4.setText("Opción 4");
        radio4.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        radio4.setForeground(new java.awt.Color(22, 45, 65));

        panelExtras.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panelExtrasLayout = new javax.swing.GroupLayout(panelExtras);
        panelExtras.setLayout(panelExtrasLayout);
        panelExtrasLayout.setHorizontalGroup(
            panelExtrasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelExtrasLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelExtrasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING))
                .addGap(16, 16, 16))
        );
        panelExtrasLayout.setVerticalGroup(
            panelExtrasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelExtrasLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGap(0, 0, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(reloj)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(txtPregunta, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(radio1, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(radio2, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(radio3, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(radio4, 0, 670, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(panelExtras, 0, 670, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(reloj))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPregunta, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(radio1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(radio2, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(radio3, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(radio4, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelExtras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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

        btnComprobar.setText("Comprobar respuesta");
        btnComprobar.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnComprobar.setForeground(new java.awt.Color(255, 255, 255));
        btnComprobar.setBackground(new java.awt.Color(19, 92, 113));
        btnComprobar.setFocusPainted(false);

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
                        .addComponent(btnComprobar)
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
                    .addComponent(btnComprobar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnComprobar;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnRevisar;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JPanel panelExtras;
    private javax.swing.JRadioButton radio1;
    private javax.swing.JRadioButton radio2;
    private javax.swing.JRadioButton radio3;
    private javax.swing.JRadioButton radio4;
    private javax.swing.JLabel reloj;
    private javax.swing.JScrollPane scrollContenido;
    private javax.swing.JTextArea txtPregunta;
    // End of variables declaration//GEN-END:variables
}
