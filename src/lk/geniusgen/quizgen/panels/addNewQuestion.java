package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.border.MatteBorder;
import lk.geniusgen.quizgen.entity.Question;

public class addNewQuestion extends javax.swing.JPanel {

    private MultipleChoiseAnswerInput mcqInput;
    private Vector<String> questionData;
    private Vector<addNewQuestion> questionPanels;

    public Question getQuestionData() {
        String questionText = questionInput.getText().trim();
        String selectedType = (String) questionTypeInput.getSelectedItem();

        boolean isAnswerEmpty = true;

        if ("Multiple Choise".equals(selectedType)) {
            MultipleChoiseAnswerInput input = (MultipleChoiseAnswerInput) answerInputArea.getComponent(0);
            Vector<String> options = input.mcqOptions();
            String correctAnswer = input.getCorrectAnswer();
            if (!options.isEmpty() || (correctAnswer != null && !correctAnswer.isEmpty())) {
                isAnswerEmpty = false;
            }

        } else if ("True / False".equals(selectedType)) {
            TrueFalseAnswerInput input = (TrueFalseAnswerInput) answerInputArea.getComponent(0);
            if (input.getSelectedBoolean() == 0 || input.getSelectedBoolean() == 1) {
                isAnswerEmpty = false;
            }

        } else if ("Short Answer".equals(selectedType)) {
            ShortAnswerInput input = (ShortAnswerInput) answerInputArea.getComponent(0);
            String shortAnswer = input.getAnswerText();
            if (shortAnswer != null && !shortAnswer.trim().isEmpty()) {
                isAnswerEmpty = false;
            }
        }

        if (questionText.isEmpty() && isAnswerEmpty) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please remove the empty question feild added.",
                    "Empty Question",
                    JOptionPane.WARNING_MESSAGE
            );
            throw new IllegalStateException("Empty question panel detected.");
        }

        Question q = new Question();
        q.setQuestion(questionText);

        if ("Multiple Choise".equals(selectedType)) {
            q.setQuestionType(1);
            MultipleChoiseAnswerInput input = (MultipleChoiseAnswerInput) answerInputArea.getComponent(0);

            Vector<String> options = input.mcqOptions();
            String correctAnswer = input.getCorrectAnswer();

            if (options.size() < 5) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please add all the options for the Multiple Choice question '" + questionText + "'",
                        "Insufficient Options",
                        JOptionPane.ERROR_MESSAGE
                );
                throw new IllegalStateException("No sufficient MCQ options provided.");
            }

            if (correctAnswer == null || correctAnswer.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please select the correct answer for the MCQ question '" + questionText + "'",
                        "Correct Answer Required",
                        JOptionPane.ERROR_MESSAGE
                );
                throw new IllegalStateException("No correct answer selected.");
            }

            q.setOptions(options);
            q.setCorrectAnswer(correctAnswer);

        } else if ("True / False".equals(selectedType)) {
            q.setQuestionType(2);
            TrueFalseAnswerInput input = (TrueFalseAnswerInput) answerInputArea.getComponent(0);

            int selectedOptionInt = input.getSelectedBoolean();
            if (selectedOptionInt == 0) {
                q.setTrueOrFalse(false);
            } else if (selectedOptionInt == 1) {
                q.setTrueOrFalse(true);
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Please select your correct answer for the True/False question '" + questionText + "'",
                        "Correct Answer Required",
                        JOptionPane.ERROR_MESSAGE
                );
                throw new IllegalStateException("No selection made for True/False input.");
            }

        } else if ("Short Answer".equals(selectedType)) {
            q.setQuestionType(3);
            ShortAnswerInput input = (ShortAnswerInput) answerInputArea.getComponent(0);
            String shortAnswer = input.getAnswerText();

            if (shortAnswer == null || shortAnswer.trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please provide the correct short answer for the question '" + questionText + "'",
                        "Short Answer Required",
                        JOptionPane.ERROR_MESSAGE
                );
                throw new IllegalStateException("Empty short answer.");
            }

            q.setCorrectAnswer(shortAnswer.trim());
            q.setOnlyThisAnsCorrect(input.isOnlyThisAnsCorrect());
        }

        return q;
    }

    public addNewQuestion(Vector<addNewQuestion> questionPanels) {
        this.questionPanels = questionPanels;
        initComponents();
        init();
    }

    private void init() {
        jPanel1.putClientProperty(FlatClientProperties.STYLE, "arc:17; border:1,1,1,1,#A0A0A0");
        questionInput.setBorder(new MatteBorder(0, 0, 1, 0, new Color(180, 180, 180)));
        questionInput.putClientProperty("JTextField.placeholderText", "Type your question here...");
        questionTypeInput.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        MultipleChoiseAnswerInput mcPanel = new MultipleChoiseAnswerInput();
        answerInputArea.removeAll();
        answerInputArea.add(mcPanel, BorderLayout.CENTER);
        answerInputArea.revalidate(); // update layout
        answerInputArea.repaint();    // refresh UI
        removeQuestionPanel.setIcon(new FlatSVGIcon("lk/geniusgen/quizgen/img/deleteIcon.svg",
                22, 25
        ));

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        questionInput = new javax.swing.JTextField();
        questionTypeInput = new javax.swing.JComboBox<>();
        answerInputArea = new javax.swing.JPanel();
        removeQuestionPanel = new javax.swing.JButton();

        setMinimumSize(new java.awt.Dimension(671, 362));
        setPreferredSize(new java.awt.Dimension(671, 362));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        questionInput.setFont(new java.awt.Font("Segoe UI Semibold", 0, 20)); // NOI18N
        questionInput.setBorder(null);
        questionInput.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                questionInputFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                questionInputFocusLost(evt);
            }
        });

        questionTypeInput.setFont(new java.awt.Font("Segoe UI Historic", 0, 16)); // NOI18N
        questionTypeInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Multiple Choise", "True / False", "Short Answer" }));
        questionTypeInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                questionTypeInputActionPerformed(evt);
            }
        });

        answerInputArea.setBackground(new java.awt.Color(255, 255, 255));
        answerInputArea.setLayout(new java.awt.BorderLayout());

        removeQuestionPanel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeQuestionPanelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(answerInputArea, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(questionInput, javax.swing.GroupLayout.PREFERRED_SIZE, 629, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 19, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(questionTypeInput, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(removeQuestionPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(questionInput, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(questionTypeInput, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(removeQuestionPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(answerInputArea, javax.swing.GroupLayout.DEFAULT_SIZE, 184, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void questionInputFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_questionInputFocusGained
        questionInput.setBorder(new MatteBorder(0, 0, 1, 0, Color.GRAY));
    }//GEN-LAST:event_questionInputFocusGained

    private void questionInputFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_questionInputFocusLost
        questionInput.setBorder(new MatteBorder(0, 0, 1, 0, new Color(180, 180, 180)));
    }//GEN-LAST:event_questionInputFocusLost

    private void questionTypeInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_questionTypeInputActionPerformed
        String selectedType = (String) questionTypeInput.getSelectedItem();
        answerInputArea.removeAll();
        if ("Multiple Choise".equals(selectedType)) {
            answerInputArea.add(new MultipleChoiseAnswerInput(), BorderLayout.CENTER);
        } else if ("True / False".equals(selectedType)) {
            answerInputArea.add(new TrueFalseAnswerInput(), BorderLayout.CENTER);
        } else if ("Short Answer".equals(selectedType)) {
            answerInputArea.add(new ShortAnswerInput(), BorderLayout.CENTER);
        }

        answerInputArea.revalidate();
        answerInputArea.repaint();
    }//GEN-LAST:event_questionTypeInputActionPerformed

    private void removeQuestionPanelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeQuestionPanelActionPerformed
        if (questionPanels.size() <= 1) {
            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "You can't delete the only question",
                    "Delete Failed",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        java.awt.Container parent = this.getParent();
        if (parent != null) {
            parent.remove(this);
            parent.revalidate();
            parent.repaint();
        }

        questionPanels.remove(this);
    }//GEN-LAST:event_removeQuestionPanelActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel answerInputArea;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField questionInput;
    private javax.swing.JComboBox<String> questionTypeInput;
    private javax.swing.JButton removeQuestionPanel;
    // End of variables declaration//GEN-END:variables
}
