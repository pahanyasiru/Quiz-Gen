
package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import java.awt.Font;

public class PlayAreaTrueFalse extends javax.swing.JPanel {
    
    private int qNo;
    private boolean correctAns;
    private String question;
    private int allQuesNo;
    private Boolean selectedAnswer = null;
    
    public PlayAreaTrueFalse(int qNo, String question, boolean correctAns , int allQuesNo) {
        
        this.qNo = qNo;
        this.question = question;
        this.correctAns = correctAns;
        this.allQuesNo = allQuesNo;
        
        initComponents();
        init();
    }
    
    private void init(){
        
        jPanel1.putClientProperty(FlatClientProperties.STYLE, "arc : 20");

        thisQNumText2.setText(String.format("%02d", qNo));
        allNoOfQuesText2.setText(String.format("%02d", allQuesNo));
        questionLabel2.setText(question);
        
        trueBtnInput2.setFocusPainted(false);
        falseBtnInput2.setFocusPainted(false);
        trueBtnInput2.setFont(new Font("Segoe UI", Font.BOLD, 22));
        falseBtnInput2.setFont(new Font("Segoe UI", Font.BOLD, 22));

        resetTFButtonStyles();

        trueBtnInput2.addActionListener(e -> {
            selectedAnswer = true;
            updateTFButtonSelection(true);
        });

        falseBtnInput2.addActionListener(e -> {
            selectedAnswer = false;
            updateTFButtonSelection(false);
        });
    }

    private void resetTFButtonStyles() {
        trueBtnInput2.putClientProperty(FlatClientProperties.STYLE, "arc: 20; borderWidth: 1; borderColor: #CBD5E1; background: #FFFFFF;");
        trueBtnInput2.setForeground(new Color(71, 85, 105));
        falseBtnInput2.putClientProperty(FlatClientProperties.STYLE, "arc: 20; borderWidth: 1; borderColor: #CBD5E1; background: #FFFFFF;");
        falseBtnInput2.setForeground(new Color(71, 85, 105));
    }

    private void updateTFButtonSelection(boolean isTrueSelected) {
        resetTFButtonStyles();
        if (isTrueSelected) {
            trueBtnInput2.putClientProperty(FlatClientProperties.STYLE, "arc: 20; borderWidth: 2; borderColor: #059669; background: #ECFDF5;");
            trueBtnInput2.setForeground(new Color(5, 150, 105));
        } else {
            falseBtnInput2.putClientProperty(FlatClientProperties.STYLE, "arc: 20; borderWidth: 2; borderColor: #DC2626; background: #FEF2F2;");
            falseBtnInput2.setForeground(new Color(220, 38, 38));
        }
    }

    public Boolean getSelectedAnswer() {
        return selectedAnswer;
    }

    public String getSelectedAnswerText() {
        if (selectedAnswer == null) {
            return null;
        }
        return selectedAnswer ? "True" : "False";
    }

    public boolean isCorrect() {
        if (selectedAnswer == null) {
            return false;
        }
        return selectedAnswer.booleanValue() == correctAns;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel7 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        thisQNumText2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        allNoOfQuesText2 = new javax.swing.JLabel();
        questionLabel2 = new javax.swing.JLabel();
        imagePanel2 = new javax.swing.JPanel();
        answerArea2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        trueBtnInput2 = new javax.swing.JButton();
        falseBtnInput2 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        jLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 51, 0));
        jLabel5.setText("Question");

        thisQNumText2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        thisQNumText2.setForeground(new java.awt.Color(102, 51, 0));
        thisQNumText2.setText("01");

        jLabel6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 51, 0));
        jLabel6.setText("of");

        allNoOfQuesText2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        allNoOfQuesText2.setForeground(new java.awt.Color(102, 51, 0));
        allNoOfQuesText2.setText("03");

        questionLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 1, 30)); // NOI18N
        questionLabel2.setText("What does a sample question mean?");

        imagePanel2.setBackground(new java.awt.Color(255, 255, 255));
        imagePanel2.setLayout(new javax.swing.BoxLayout(imagePanel2, javax.swing.BoxLayout.LINE_AXIS));

        answerArea2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new java.awt.GridLayout(1, 2, 20, 0));

        trueBtnInput2.setFont(new java.awt.Font("Segoe UI Historic", 0, 30)); // NOI18N
        trueBtnInput2.setText("True");
        jPanel4.add(trueBtnInput2);

        falseBtnInput2.setFont(new java.awt.Font("Segoe UI Historic", 0, 30)); // NOI18N
        falseBtnInput2.setText("False");
        falseBtnInput2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                falseBtnInputActionPerformed(evt);
            }
        });
        jPanel4.add(falseBtnInput2);

        javax.swing.GroupLayout answerArea2Layout = new javax.swing.GroupLayout(answerArea2);
        answerArea2.setLayout(answerArea2Layout);
        answerArea2Layout.setHorizontalGroup(
            answerArea2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(answerArea2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        answerArea2Layout.setVerticalGroup(
            answerArea2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(answerArea2Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(43, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(imagePanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(answerArea2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(thisQNumText2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(allNoOfQuesText2)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(questionLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 750, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(thisQNumText2)
                    .addComponent(jLabel6)
                    .addComponent(allNoOfQuesText2))
                .addGap(29, 29, 29)
                .addComponent(questionLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(imagePanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(answerArea2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(210, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 39, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void falseBtnInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_falseBtnInputActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_falseBtnInputActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel allNoOfQuesText;
    private javax.swing.JLabel allNoOfQuesText1;
    private javax.swing.JLabel allNoOfQuesText2;
    private javax.swing.JPanel answerArea;
    private javax.swing.JPanel answerArea1;
    private javax.swing.JPanel answerArea2;
    private javax.swing.JButton falseBtnInput;
    private javax.swing.JButton falseBtnInput1;
    private javax.swing.JButton falseBtnInput2;
    private javax.swing.JPanel imagePanel;
    private javax.swing.JPanel imagePanel1;
    private javax.swing.JPanel imagePanel2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JLabel questionLabel;
    private javax.swing.JLabel questionLabel1;
    private javax.swing.JLabel questionLabel2;
    private javax.swing.JLabel thisQNumText;
    private javax.swing.JLabel thisQNumText1;
    private javax.swing.JLabel thisQNumText2;
    private javax.swing.JButton trueBtnInput;
    private javax.swing.JButton trueBtnInput1;
    private javax.swing.JButton trueBtnInput2;
    // End of variables declaration//GEN-END:variables
}
