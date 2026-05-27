package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.FlatClientProperties;
import java.util.Vector;

public class MultipleChoiseAnswerInput extends javax.swing.JPanel {

    public MultipleChoiseAnswerInput() {
        initComponents();
        init();
    }

    private void init() {
        optionAns1.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        optionAns2.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        optionAns3.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        optionAns4.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        optionAns5.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        optionAns1.putClientProperty("JTextField.placeholderText", "Option 01");
        optionAns2.putClientProperty("JTextField.placeholderText", "Option 02");
        optionAns3.putClientProperty("JTextField.placeholderText", "Option 03");
        optionAns4.putClientProperty("JTextField.placeholderText", "Option 04");
        optionAns5.putClientProperty("JTextField.placeholderText", "Option 05");

        buttonGroup1.add(optionRadioBtn5);
        buttonGroup1.add(optionRadioBtn4);
        buttonGroup1.add(optionRadioBtn1);
        buttonGroup1.add(optionRadioBtn3);
        buttonGroup1.add(optionRadioBtn2);

    }

    public Vector mcqOptions() {
        Vector<String> options = new Vector<>();

        if (!optionAns1.getText().trim().isEmpty()) {
            options.add(optionAns1.getText().trim());
        }
        if (!optionAns4.getText().trim().isEmpty()) {
            options.add(optionAns4.getText().trim());
        }
        if (!optionAns2.getText().trim().isEmpty()) {
            options.add(optionAns2.getText().trim());
        }
        if (!optionAns5.getText().trim().isEmpty()) {
            options.add(optionAns5.getText().trim());
        }
        if (!optionAns3.getText().trim().isEmpty()) {
            options.add(optionAns3.getText().trim());
        }

        return options;
    }

    public String getCorrectAnswer() {
        if (optionRadioBtn1.isSelected()) {
            return optionAns1.getText().trim();
        }
        if (optionRadioBtn2.isSelected()) {
            return optionAns2.getText().trim();
        }
        if (optionRadioBtn3.isSelected()) {
            return optionAns3.getText().trim();
        }
        if (optionRadioBtn4.isSelected()) {
            return optionAns4.getText().trim();
        }
        if (optionRadioBtn5.isSelected()) {
            return optionAns5.getText().trim();
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        optionAns2 = new javax.swing.JTextField();
        optionAns5 = new javax.swing.JTextField();
        optionAns1 = new javax.swing.JTextField();
        optionAns4 = new javax.swing.JTextField();
        optionAns3 = new javax.swing.JTextField();
        optionRadioBtn5 = new javax.swing.JRadioButton();
        optionRadioBtn4 = new javax.swing.JRadioButton();
        optionRadioBtn1 = new javax.swing.JRadioButton();
        optionRadioBtn3 = new javax.swing.JRadioButton();
        optionRadioBtn2 = new javax.swing.JRadioButton();

        setMinimumSize(new java.awt.Dimension(684, 184));
        setPreferredSize(new java.awt.Dimension(684, 184));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        optionAns2.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N

        optionAns5.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N
        optionAns5.setPreferredSize(new java.awt.Dimension(68, 31));

        optionAns1.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N

        optionAns4.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N
        optionAns4.setPreferredSize(new java.awt.Dimension(68, 31));

        optionAns3.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N

        optionRadioBtn5.setFont(new java.awt.Font("Segoe UI", 0, 100)); // NOI18N
        optionRadioBtn5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        optionRadioBtn5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        optionRadioBtn4.setFont(new java.awt.Font("Segoe UI", 0, 100)); // NOI18N
        optionRadioBtn4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        optionRadioBtn4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        optionRadioBtn1.setFont(new java.awt.Font("Segoe UI", 0, 100)); // NOI18N
        optionRadioBtn1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        optionRadioBtn1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        optionRadioBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionRadioBtn1ActionPerformed(evt);
            }
        });

        optionRadioBtn3.setFont(new java.awt.Font("Segoe UI", 0, 100)); // NOI18N
        optionRadioBtn3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        optionRadioBtn3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        optionRadioBtn2.setFont(new java.awt.Font("Segoe UI", 0, 100)); // NOI18N
        optionRadioBtn2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        optionRadioBtn2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(optionRadioBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(optionAns3, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(optionRadioBtn1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(optionRadioBtn2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(optionAns1, javax.swing.GroupLayout.DEFAULT_SIZE, 287, Short.MAX_VALUE)
                            .addComponent(optionAns2))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(optionRadioBtn4, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                    .addComponent(optionRadioBtn5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(optionAns5, javax.swing.GroupLayout.DEFAULT_SIZE, 283, Short.MAX_VALUE)
                    .addComponent(optionAns4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(optionRadioBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(optionAns4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(optionAns5, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(optionRadioBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(optionRadioBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(optionAns1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(optionAns2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(optionRadioBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(optionAns3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(optionRadioBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(28, Short.MAX_VALUE))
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

    private void optionRadioBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optionRadioBtn1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_optionRadioBtn1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField optionAns1;
    private javax.swing.JTextField optionAns2;
    private javax.swing.JTextField optionAns3;
    private javax.swing.JTextField optionAns4;
    private javax.swing.JTextField optionAns5;
    private javax.swing.JRadioButton optionRadioBtn1;
    private javax.swing.JRadioButton optionRadioBtn2;
    private javax.swing.JRadioButton optionRadioBtn3;
    private javax.swing.JRadioButton optionRadioBtn4;
    private javax.swing.JRadioButton optionRadioBtn5;
    // End of variables declaration//GEN-END:variables
}
