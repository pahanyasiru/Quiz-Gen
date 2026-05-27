
package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;

public class ShortAnswerInput extends javax.swing.JPanel {
    
    private boolean isShortAnsChecked = false;

    public ShortAnswerInput() {
        initComponents();
        init();
    }
    
    private void init(){
        shortAnsInput.putClientProperty("JTextArea.placeholderText", "Answer Area");
    }
    
    public String getAnswerText(){
        String correctAns = shortAnsInput.getText();
        return correctAns;
    }
    
    public boolean isOnlyThisAnsCorrect(){
        if(checkShortAnswer.isSelected()){
            return true;
        }else{
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        shortAnsInput = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        checkShortAnswer = new javax.swing.JToggleButton();

        setMinimumSize(new java.awt.Dimension(684, 184));
        setPreferredSize(new java.awt.Dimension(684, 184));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        shortAnsInput.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N
        shortAnsInput.setLineWrap(true);
        shortAnsInput.setRows(4);
        jScrollPane1.setViewportView(shortAnsInput);

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setText("Give marks for this answer only");

        checkShortAnswer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                checkShortAnswerMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(checkShortAnswer, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(checkShortAnswer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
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

    private void checkShortAnswerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_checkShortAnswerMouseClicked
        isShortAnsChecked = !isShortAnsChecked;

        if (isShortAnsChecked) {
            checkShortAnswer.setBackground(new Color(153, 102, 24));
            checkShortAnswer.setIcon(new FlatSVGIcon("lk/geniusgen/quizgen/img/whiteTick.svg", 25, 25));
        } else {
            checkShortAnswer.setBackground(null);
            checkShortAnswer.setIcon(null);
        }
    }//GEN-LAST:event_checkShortAnswerMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton checkShortAnswer;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea shortAnsInput;
    // End of variables declaration//GEN-END:variables
}
