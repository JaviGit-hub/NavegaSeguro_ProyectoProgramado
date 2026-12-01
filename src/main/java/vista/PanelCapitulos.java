package vista;

import javax.swing.*;
import java.util.function.IntConsumer;

public class PanelCapitulos extends JPanel {

    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public PanelCapitulos() {
        initComponents();
    }

    public PanelCapitulos(String[] titulos, String[] estados, IntConsumer abrir, Runnable menu) {
        this();
        JButton[] botones = {btnCapitulo1, btnCapitulo2, btnCapitulo3, btnCapitulo4, btnCapitulo5};
        JLabel[] etiquetas = {lblEstado1, lblEstado2, lblEstado3, lblEstado4, lblEstado5};
        for (int i = 0; i < botones.length; i++) {
            final int indice = i;
            boolean disponible = i < titulos.length;
            botones[i].setVisible(disponible);
            etiquetas[i].setVisible(disponible);
            if (disponible) {
                botones[i].setText((i + 1) + ". " + titulos[i]);
                etiquetas[i].setText(estados[i]);
                botones[i].addActionListener(e -> abrir.accept(indice));
            }
        }
        panelExtras.setLayout(new java.awt.GridLayout(0, 1, 0, 8));
        for (int i = botones.length; i < titulos.length; i++) {
            final int indice = i;
            JPanel fila = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
            JButton boton = new JButton((i + 1) + ". " + titulos[i]);
            boton.addActionListener(e -> abrir.accept(indice));

            fila.add(boton);
            fila.add(new JLabel(estados[i]));
        }
        panelExtras.setVisible(titulos.length > botones.length);
        btnMenu.addActionListener(e -> menu.run());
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
        btnCapitulo1 = new javax.swing.JButton();
        lblEstado1 = new javax.swing.JLabel();
        btnCapitulo2 = new javax.swing.JButton();
        lblEstado2 = new javax.swing.JLabel();
        btnCapitulo3 = new javax.swing.JButton();
        lblEstado3 = new javax.swing.JLabel();
        btnCapitulo4 = new javax.swing.JButton();
        lblEstado4 = new javax.swing.JLabel();
        btnCapitulo5 = new javax.swing.JButton();
        lblEstado5 = new javax.swing.JLabel();
        panelExtras = new javax.swing.JPanel();
        btnMenu = new javax.swing.JButton();

        setBackground(new java.awt.Color(239, 244, 248));

        lblMarca.setText("NAVEGA SEGURO  /  SEGURIDAD DIGITAL");
        lblMarca.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(22, 45, 65));

        lblTitulo.setText("Capítulos");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(22, 45, 65));

        lblSubtitulo.setText("Elige una unidad. Puedes revisar cualquiera en el orden que prefieras.");
        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(22, 45, 65));

        scrollContenido.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));

        btnCapitulo1.setText("1. Contraseñas seguras");
        btnCapitulo1.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulo1.setForeground(new java.awt.Color(255, 255, 255));
        btnCapitulo1.setBackground(new java.awt.Color(19, 92, 113));
        btnCapitulo1.setFocusPainted(false);

        lblEstado1.setText("Pendiente");
        lblEstado1.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblEstado1.setForeground(new java.awt.Color(22, 45, 65));

        btnCapitulo2.setText("2. Mensajes sospechosos");
        btnCapitulo2.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulo2.setForeground(new java.awt.Color(255, 255, 255));
        btnCapitulo2.setBackground(new java.awt.Color(19, 92, 113));
        btnCapitulo2.setFocusPainted(false);

        lblEstado2.setText("Pendiente");
        lblEstado2.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblEstado2.setForeground(new java.awt.Color(22, 45, 65));

        btnCapitulo3.setText("3. Protección de datos");
        btnCapitulo3.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulo3.setForeground(new java.awt.Color(255, 255, 255));
        btnCapitulo3.setBackground(new java.awt.Color(19, 92, 113));
        btnCapitulo3.setFocusPainted(false);

        lblEstado3.setText("Pendiente");
        lblEstado3.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblEstado3.setForeground(new java.awt.Color(22, 45, 65));

        btnCapitulo4.setText("4. Redes y dispositivos");
        btnCapitulo4.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulo4.setForeground(new java.awt.Color(255, 255, 255));
        btnCapitulo4.setBackground(new java.awt.Color(19, 92, 113));
        btnCapitulo4.setFocusPainted(false);

        lblEstado4.setText("Pendiente");
        lblEstado4.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblEstado4.setForeground(new java.awt.Color(22, 45, 65));

        btnCapitulo5.setText("5. Comportamiento responsable");
        btnCapitulo5.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnCapitulo5.setForeground(new java.awt.Color(255, 255, 255));
        btnCapitulo5.setBackground(new java.awt.Color(19, 92, 113));
        btnCapitulo5.setFocusPainted(false);

        lblEstado5.setText("Pendiente");
        lblEstado5.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        lblEstado5.setForeground(new java.awt.Color(22, 45, 65));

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
                        .addComponent(btnCapitulo1)
                        .addGap(8, 8, 8)
                        .addComponent(lblEstado1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnCapitulo2)
                        .addGap(8, 8, 8)
                        .addComponent(lblEstado2)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnCapitulo3)
                        .addGap(8, 8, 8)
                        .addComponent(lblEstado3)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnCapitulo4)
                        .addGap(8, 8, 8)
                        .addComponent(lblEstado4)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(btnCapitulo5)
                        .addGap(8, 8, 8)
                        .addComponent(lblEstado5)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelContenidoLayout.createSequentialGroup()
                        .addComponent(panelExtras, 0, 670, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulo1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstado1))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstado2))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulo3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstado3))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulo4, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstado4))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulo5, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstado5))
                .addGap(8, 8, 8)
                .addGroup(panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelExtras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        scrollContenido.setViewportView(panelContenido);

        btnMenu.setText("Menú principal");
        btnMenu.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(22, 45, 65));
        btnMenu.setFocusPainted(false);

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
                    .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapitulo1;
    private javax.swing.JButton btnCapitulo2;
    private javax.swing.JButton btnCapitulo3;
    private javax.swing.JButton btnCapitulo4;
    private javax.swing.JButton btnCapitulo5;
    private javax.swing.JButton btnMenu;
    private javax.swing.JLabel lblEstado1;
    private javax.swing.JLabel lblEstado2;
    private javax.swing.JLabel lblEstado3;
    private javax.swing.JLabel lblEstado4;
    private javax.swing.JLabel lblEstado5;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JPanel panelExtras;
    private javax.swing.JScrollPane scrollContenido;
    // End of variables declaration//GEN-END:variables
}
