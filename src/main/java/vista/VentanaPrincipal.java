package vista;

import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    // Constructor sin parámetros para el diseñador gráfico de NetBeans.
    public VentanaPrincipal() {
        initComponents();
        setSize(1100, 600);
        setMinimumSize(new java.awt.Dimension(1000, 600));
        setLocationRelativeTo(null);
    }

    public VentanaPrincipal(Runnable cerrar) {
        this();
        setLocationRelativeTo(null);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                cerrar.run();
            }
        });
    }

    public void mostrar(JPanel panel) {
        setContentPane(panel);
        revalidate();
        repaint();
    }

    public void aviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Navega Seguro", JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean confirmar(String mensaje) {
        return JOptionPane.showConfirmDialog(this, mensaje, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    /**
     * Código generado para el formulario. Modificar desde la pestaña Design.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelInicial = new javax.swing.JPanel();
        lblPresentacion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Navega Seguro | Libro interactivo");
        setMinimumSize(new java.awt.Dimension(820, 620));

        panelInicial.setBackground(new java.awt.Color(239, 244, 248));

        lblPresentacion.setFont(new java.awt.Font("SansSerif", 1, 28)); // NOI18N
        lblPresentacion.setForeground(new java.awt.Color(22, 45, 65));
        lblPresentacion.setText("Navega Seguro");

        javax.swing.GroupLayout panelInicialLayout = new javax.swing.GroupLayout(panelInicial);
        panelInicial.setLayout(panelInicialLayout);
        panelInicialLayout.setHorizontalGroup(
            panelInicialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInicialLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblPresentacion)
                .addGap(0, 16, Short.MAX_VALUE))
        );
        panelInicialLayout.setVerticalGroup(
            panelInicialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInicialLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblPresentacion)
                .addGap(0, 16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(panelInicial, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(panelInicial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblPresentacion;
    private javax.swing.JPanel panelInicial;
    // End of variables declaration//GEN-END:variables
}
