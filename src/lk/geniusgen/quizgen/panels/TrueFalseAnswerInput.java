package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.FlatClientProperties;

public class TrueFalseAnswerInput extends javax.swing.JPanel {

    public TrueFalseAnswerInput() {
        initComponents();
        init();
    }

    private void init() {
        jTextField1.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        jTextField2.putClientProperty(FlatClientProperties.STYLE, "arc:15");

        buttonGroup1.add(trueRadioBtn);
        buttonGroup1.add(falseRadioBtn);
    }

    public int getSelectedBoolean() {
        if (falseRadioBtn.isSelected()) {
            return 0;
        } else if (trueRadioBtn.isSelected()) {
            return 1;
        } else {
            return -1;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        trueRadioBtn = new javax.swing.JRadioButton();
        jTextField1 = new javax.swing.JTextField();
        falseRadioBtn = new javax.swing.JRadioButton();
        jTextField2 = new javax.swing.JTextField();

        setMinimumSize(new java.awt.Dimension(684, 184));
        setPreferredSize(new java.awt.Dimension(684, 184));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        trueRadioBtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        trueRadioBtn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        trueRadioBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        trueRadioBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                trueRadioBtnActionPerformed(evt);
            }
        });

        jTextField1.setEditable(false);
        jTextField1.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N
        jTextField1.setText("  True");

        falseRadioBtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        falseRadioBtn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        falseRadioBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        falseRadioBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                falseRadioBtnActionPerformed(evt);
            }
        });

        jTextField2.setEditable(false);
        jTextField2.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N
        jTextField2.setText("  False");
        jTextField2.setPreferredSize(new java.awt.Dimension(68, 31));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(trueRadioBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(falseRadioBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(299, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(trueRadioBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(falseRadioBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(74, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void trueRadioBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_trueRadioBtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_trueRadioBtnActionPerformed

    private void falseRadioBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_falseRadioBtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_falseRadioBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JRadioButton falseRadioBtn;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JRadioButton trueRadioBtn;
    // End of variables declaration//GEN-END:variables
}
