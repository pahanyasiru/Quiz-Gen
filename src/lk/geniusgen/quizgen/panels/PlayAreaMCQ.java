package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import java.awt.Font;
import java.util.Vector;
import javax.swing.JButton;

public class PlayAreaMCQ extends javax.swing.JPanel {

    private Vector<String> mcqOptions;
    private int qNo;
    private int correctOption;
    private String question;
    private int allQuesNo;
    private String selectedAnswer;
    private String correctAnswerText;
    private JButton[] optionButtons;

    public PlayAreaMCQ(int qNo, String question, Vector mcqOptions, int correctOption, int allQuesNo) {

        this.qNo = qNo;
        this.question = question;
        this.mcqOptions = mcqOptions;
        this.correctOption = correctOption;
        this.allQuesNo = allQuesNo;

        initComponents();
        init();

    }

    private void init() {

        jPanel1.putClientProperty(FlatClientProperties.STYLE, "arc : 20");

        thisQNumText.setText(String.format("%02d", qNo));
        allNoOfQuesText.setText(String.format("%02d", allQuesNo));
        questionLabel.setText(question);

        answersBtnGroup.add(jButton1);
        answersBtnGroup.add(jButton2);
        answersBtnGroup.add(jButton3);
        answersBtnGroup.add(jButton4);
        answersBtnGroup.add(jButton5);

        optionButtons = new JButton[]{jButton1, jButton2, jButton3, jButton4, jButton5};

        for (JButton btn : optionButtons) {
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            btn.setPreferredSize(null);
            btn.setMinimumSize(null);
            btn.setMaximumSize(null);
            btn.addActionListener(e -> {
                selectedAnswer = btn.getText();
                updateButtonSelection(btn);
            });
        }
        resetButtonStyles();

        if (mcqOptions != null && mcqOptions.size() > 0) {
            jButton1.setText((String) mcqOptions.get(0));
            jButton1.setVisible(true);
        } else {
            jButton1.setVisible(false);
        }
        if (mcqOptions != null && mcqOptions.size() > 1) {
            jButton2.setText((String) mcqOptions.get(1));
            jButton2.setVisible(true);
        } else {
            jButton2.setVisible(false);
        }
        if (mcqOptions != null && mcqOptions.size() > 2) {
            jButton3.setText((String) mcqOptions.get(2));
            jButton3.setVisible(true);
        } else {
            jButton3.setVisible(false);
        }
        if (mcqOptions != null && mcqOptions.size() > 3) {
            jButton4.setText((String) mcqOptions.get(3));
            jButton4.setVisible(true);
        } else {
            jButton4.setVisible(false);
        }
        if (mcqOptions != null && mcqOptions.size() > 4) {
            jButton5.setText((String) mcqOptions.get(4));
            jButton5.setVisible(true);
        } else {
            jButton5.setVisible(false);
        }
    }

    private void resetButtonStyles() {
        for (JButton btn : optionButtons) {
            btn.putClientProperty(FlatClientProperties.STYLE, "arc: 16; borderWidth: 1; borderColor: #CBD5E1; background: #FFFFFF;");
            btn.setForeground(new Color(71, 85, 105));
        }
    }

    private void updateButtonSelection(JButton selectedBtn) {
        resetButtonStyles();
        if (selectedBtn != null) {
            selectedBtn.putClientProperty(FlatClientProperties.STYLE, "arc: 16; borderWidth: 2; borderColor: #4338CA; background: #EEF2FF;");
            selectedBtn.setForeground(new Color(67, 56, 202));
        }
    }

    public String getSelectedAnswer() {
        return selectedAnswer;
    }

    public void setCorrectAnswerText(String correctAnswerText) {
        this.correctAnswerText = correctAnswerText;
    }

    public String getCorrectAnswerText() {
        return correctAnswerText;
    }

    public boolean isCorrect() {
        if (selectedAnswer == null) {
            return false;
        }
        if (correctAnswerText != null) {
            return selectedAnswer.trim().equalsIgnoreCase(correctAnswerText.trim());
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        answersBtnGroup = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        thisQNumText = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        allNoOfQuesText = new javax.swing.JLabel();
        questionLabel = new javax.swing.JLabel();
        imagePanel = new javax.swing.JPanel();
        answerArea = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));
        setOpaque(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 51, 0));
        jLabel1.setText("Question");

        thisQNumText.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        thisQNumText.setForeground(new java.awt.Color(102, 51, 0));
        thisQNumText.setText("01");

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 51, 0));
        jLabel3.setText("of");

        allNoOfQuesText.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        allNoOfQuesText.setForeground(new java.awt.Color(102, 51, 0));
        allNoOfQuesText.setText("03");

        questionLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 30)); // NOI18N
        questionLabel.setText("What does a sample question mean?");

        imagePanel.setBackground(new java.awt.Color(255, 255, 255));
        imagePanel.setLayout(new javax.swing.BoxLayout(imagePanel, javax.swing.BoxLayout.LINE_AXIS));

        answerArea.setBackground(new java.awt.Color(255, 255, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.GridLayout(1, 2, 10, 0));

        jButton1.setFont(new java.awt.Font("Dubai Medium", 0, 20)); // NOI18N
        jButton1.setForeground(new java.awt.Color(102, 102, 102));
        jButton1.setText("Answer 01");
        jButton1.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        jButton1.setMaximumSize(new java.awt.Dimension(40, 23));
        jButton1.setMinimumSize(new java.awt.Dimension(40, 23));
        jButton1.setPreferredSize(new java.awt.Dimension(40, 23));
        jPanel3.add(jButton1);

        jButton4.setFont(new java.awt.Font("Dubai Medium", 0, 20)); // NOI18N
        jButton4.setForeground(new java.awt.Color(102, 102, 102));
        jButton4.setText("Answer 04");
        jButton4.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        jPanel3.add(jButton4);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new java.awt.GridLayout(1, 2, 10, 0));

        jButton2.setFont(new java.awt.Font("Dubai Medium", 0, 20)); // NOI18N
        jButton2.setForeground(new java.awt.Color(102, 102, 102));
        jButton2.setText("Answer 02");
        jButton2.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        jPanel4.add(jButton2);

        jButton5.setFont(new java.awt.Font("Dubai Medium", 0, 20)); // NOI18N
        jButton5.setForeground(new java.awt.Color(102, 102, 102));
        jButton5.setText("Answer 05");
        jButton5.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        jPanel4.add(jButton5);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.GridLayout(1, 2, 10, 0));

        jButton3.setFont(new java.awt.Font("Dubai Medium", 0, 20)); // NOI18N
        jButton3.setForeground(new java.awt.Color(102, 102, 102));
        jButton3.setText("Answer 03");
        jButton3.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton3);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 65, Short.MAX_VALUE)
        );

        jPanel5.add(jPanel6);

        javax.swing.GroupLayout answerAreaLayout = new javax.swing.GroupLayout(answerArea);
        answerArea.setLayout(answerAreaLayout);
        answerAreaLayout.setHorizontalGroup(
            answerAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(answerAreaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(answerAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 672, Short.MAX_VALUE))
                .addContainerGap())
        );
        answerAreaLayout.setVerticalGroup(
            answerAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(answerAreaLayout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(imagePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(answerArea, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(thisQNumText)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(allNoOfQuesText)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(questionLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(thisQNumText)
                    .addComponent(jLabel3)
                    .addComponent(allNoOfQuesText))
                .addGap(29, 29, 29)
                .addComponent(questionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(imagePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(answerArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(119, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 39, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel allNoOfQuesText;
    private javax.swing.JPanel answerArea;
    private javax.swing.ButtonGroup answersBtnGroup;
    private javax.swing.JPanel imagePanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JLabel questionLabel;
    private javax.swing.JLabel thisQNumText;
    // End of variables declaration//GEN-END:variables
}
