package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.border.MatteBorder;
import lk.geniusgen.quizgen.connection.OfflineConnection;
import lk.geniusgen.quizgen.entity.Quiz;
import lk.geniusgen.quizgen.entity.Question;
import lk.geniusgen.quizgen.entity.QuizVisibility;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import lk.geniusgen.quizgen.gui.Home;

public class CreateNewQuiz extends javax.swing.JPanel {

    private Vector<addNewQuestion> questionPanels = new Vector<>();
    private final Home home;

    public CreateNewQuiz(Home home) {
        this.home = home;
        initComponents();
        init();
        addFirstQuestion();
    }

    private void init() {
        jButton1.putClientProperty(FlatClientProperties.STYLE, "arc : 12");
        saveDraftButton.putClientProperty(FlatClientProperties.STYLE, "arc : 12");
        timeLimitInput.putClientProperty(FlatClientProperties.STYLE, "arc : 12");
        timeLimitInput.putClientProperty("JTextField.placeholderText", "e.g ; 45");
        subjectInput.putClientProperty(FlatClientProperties.STYLE, "arc : 12");
        subjectInput.putClientProperty("JTextField.placeholderText", "Enter Subject");
        jPanel4.putClientProperty(FlatClientProperties.STYLE, "arc:17; border:1,1,1,1,#A0A0A0");
        DefaultComboBoxModel<String> dcm = new DefaultComboBoxModel<>(QuizVisibility.getQuizVisibilityOptions());
        quizVisibilityInput.setModel(dcm);

        addNewQuestionButton.setBorder(BorderFactory.createDashedBorder(
                new Color(150, 150, 150), // dash color
                2.0f, // thickness
                5.0f, // dash length
                3.0f, // dash space
                true // rounded corners
        ));
        quizTitleInput.setFocusTraversalKeysEnabled(false);
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(16);
        jPanel5.setFocusable(true);

    }

    private void addFirstQuestion() {
        addNewQuestion newQuestionPanel = new addNewQuestion(questionPanels);
        questionPanels.add(newQuestionPanel);
        jPanel8.add(newQuestionPanel);
        jPanel8.revalidate();
        jPanel8.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        quizTitleInput = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        saveDraftButton = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel6 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        quizVisibilityInput = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        timeLimitInput = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        subjectInput = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        addNewQuestionButton = new javax.swing.JButton();

        quizTitleInput.setBackground(new java.awt.Color(242, 242, 242));
        quizTitleInput.setFont(new java.awt.Font("Segoe UI", 1, 31)); // NOI18N
        quizTitleInput.setText("Untitled Quiz");
        quizTitleInput.setBorder(null);
        quizTitleInput.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                quizTitleInputFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                quizTitleInputFocusLost(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(102, 51, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Publish & View");

        saveDraftButton.setBackground(new java.awt.Color(204, 102, 0));
        saveDraftButton.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        saveDraftButton.setForeground(new java.awt.Color(255, 255, 255));
        saveDraftButton.setText("Save Draft");
        saveDraftButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveDraftButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(quizTitleInput, javax.swing.GroupLayout.PREFERRED_SIZE, 390, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 162, Short.MAX_VALUE)
                .addComponent(saveDraftButton, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(saveDraftButton, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(quizTitleInput, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jScrollPane1.setBackground(new java.awt.Color(242, 242, 242));
        jScrollPane1.setBorder(null);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(280, 350));

        jLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 1, 20)); // NOI18N
        jLabel2.setText("Quiz Settings");

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Time Limit (minutes)");

        quizVisibilityInput.setFont(new java.awt.Font("Segoe UI Historic", 0, 16)); // NOI18N
        quizVisibilityInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quizVisibilityInputActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Subject");

        timeLimitInput.setFont(new java.awt.Font("Segoe UI Historic", 0, 16)); // NOI18N
        timeLimitInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                timeLimitInputActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Visibility");

        subjectInput.setFont(new java.awt.Font("Segoe UI Historic", 0, 16)); // NOI18N
        subjectInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                subjectInputActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(subjectInput, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(quizVisibilityInput, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5)
                    .addComponent(jLabel3)
                    .addComponent(timeLimitInput, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(quizVisibilityInput, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(timeLimitInput, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(subjectInput, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jPanel5FocusLost(evt);
            }
        });
        jPanel5.setLayout(new javax.swing.BoxLayout(jPanel5, javax.swing.BoxLayout.Y_AXIS));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new javax.swing.BoxLayout(jPanel8, javax.swing.BoxLayout.Y_AXIS));
        jPanel5.add(jPanel8);

        jPanel7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel7MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel7MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel7MouseExited(evt);
            }
        });

        addNewQuestionButton.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N
        addNewQuestionButton.setForeground(new java.awt.Color(153, 153, 153));
        addNewQuestionButton.setText("+ Add New Question");
        addNewQuestionButton.setBorder(null);
        addNewQuestionButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addNewQuestionButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(addNewQuestionButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(addNewQuestionButton, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 346, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(169, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel6);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 556, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void quizTitleInputFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_quizTitleInputFocusGained
        quizTitleInput.setBorder(new MatteBorder(0, 0, 2, 0, Color.GRAY));
    }//GEN-LAST:event_quizTitleInputFocusGained

    private void quizTitleInputFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_quizTitleInputFocusLost
        quizTitleInput.setBorder(null);
    }//GEN-LAST:event_quizTitleInputFocusLost

    private void jPanel7MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel7MouseEntered
        addNewQuestionButton.setBorder(BorderFactory.createDashedBorder(
                new Color(100, 100, 220),
                2.0f,
                5.0f,
                3.0f,
                true
        ));
        addNewQuestionButton.setForeground(new Color(100, 100, 220));
    }//GEN-LAST:event_jPanel7MouseEntered

    private void jPanel7MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel7MouseExited
        addNewQuestionButton.setBorder(BorderFactory.createDashedBorder(
                new Color(150, 150, 150),
                2.0f,
                5.0f,
                3.0f,
                true
        ));
        addNewQuestionButton.setForeground(new Color(150, 150, 150));
    }//GEN-LAST:event_jPanel7MouseExited

    private void quizVisibilityInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quizVisibilityInputActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_quizVisibilityInputActionPerformed

    private void jPanel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel7MouseClicked

    }//GEN-LAST:event_jPanel7MouseClicked

    private void addNewQuestionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addNewQuestionButtonActionPerformed
        addNewQuestion newQuestionPanel = new addNewQuestion(questionPanels);
        jPanel8.add(newQuestionPanel);
        questionPanels.add(newQuestionPanel);
        jPanel8.revalidate();
        jPanel8.repaint();
    }//GEN-LAST:event_addNewQuestionButtonActionPerformed

    private void jPanel5FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jPanel5FocusLost

    }//GEN-LAST:event_jPanel5FocusLost

    private void saveDraftButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveDraftButtonActionPerformed

        Quiz draft = new Quiz();

        String title = quizTitleInput.getText().trim();
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Quiz title cannot be empty.", "Enter Quiz Title", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (title.length() > 45) {
            JOptionPane.showMessageDialog(null, "Quiz title cannot exceed 45 characters.", "Invalid Quiz Title", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String timeText = timeLimitInput.getText().trim();
        int time;
        try {
            time = Integer.parseInt(timeText);
            if (time <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please add a valid time limit.", "Invalid Time Limit", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectedVisibility = (String) quizVisibilityInput.getSelectedItem();
        if (selectedVisibility == null || selectedVisibility.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please select the quiz visibility.", "Select Quiz Visibility", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String quizSubject = subjectInput.getText().trim();
        if (quizSubject.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Subject cannot be empty.", "Enter Subject", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (quizSubject.length() > 15) {
            JOptionPane.showMessageDialog(null, "Subject cannot exceed 10 characters.", "Invalid Title", JOptionPane.ERROR_MESSAGE);
            return;
        }

        QuizVisibility selectedEnum = QuizVisibility.returnVisibilityId(selectedVisibility);
        int visibilityId = selectedEnum.getVisibilityId();

        draft.setQuizTitle(title);
        draft.setTimeLimit(time);
        draft.setSubject(quizSubject);
        draft.setVisibility(visibilityId);

        for (addNewQuestion panel : questionPanels) {
            try {
                Question q = panel.getQuestionData();
                draft.addQuestion(q);
            } catch (IllegalStateException e) {
                return;
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error validating question: " + e.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        if (questionPanels == null || questionPanels.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Should at least add one question to save this as a draft.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String addedTime = LocalDateTime.now().format(dtf);

        try {
            String quizInsertQuery = "INSERT INTO `quiz`(`name`, `time`, `quiz_visibility_id`, `subject`, `quiz_status_id`,`added_time`) "
                    + "VALUES ('" + draft.getQuizTitle().replace("'", "''") + "', '"
                    + draft.getTimeLimit() + "', '"
                    + draft.getVisibility() + "', '"
                    + draft.getSubject() + "', '1', '" + addedTime + "')";
            OfflineConnection.executeIUD(quizInsertQuery);

            int quizId = 0;
            ResultSet rs = OfflineConnection.executeSearch("SELECT LAST_INSERT_ID() AS id");
            if (rs.next()) {
                quizId = rs.getInt("id");
            }

            if (quizId == 0) {
                JOptionPane.showMessageDialog(null, "Quiz ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            for (Question q : draft.getQuestions()) {

                int questionType = q.getQuestionType();

                String questionInsertQuery = "INSERT INTO `question`(`quiz_id`, `question`, `question_type_id`) VALUES ('"
                        + quizId + "', '"
                        + q.getQuestion().replace("'", "''") + "','" + questionType + "')";
                OfflineConnection.executeIUD(questionInsertQuery);

                int questionId = 0;
                ResultSet qrs = OfflineConnection.executeSearch("SELECT LAST_INSERT_ID() AS id");
                if (qrs.next()) {
                    questionId = qrs.getInt("id");
                }

                if (questionType == 1) {
                    for (String opt : q.getOptions()) {

                        if (opt.length() > 40) {
                            JOptionPane.showMessageDialog(null, "MCQ answer '" + opt + "' is too long", "Validation Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        boolean isCorrect = opt.equals(q.getCorrectAnswer());
                        String mcqInsertQuery = "INSERT INTO `mcq_answers`(`mcq_option`, `is_correct`) VALUES ('"
                                + opt.replace("'", "''") + "', '" + (isCorrect ? 1 : 0) + "')";
                        OfflineConnection.executeIUD(mcqInsertQuery);

                        int answerId = 0;
                        ResultSet ars = OfflineConnection.executeSearch("SELECT LAST_INSERT_ID() AS id");
                        if (ars.next()) {
                            answerId = ars.getInt("id");
                        }

                        String mapInsert = "INSERT INTO `question_ans_map`(`question_id`, `answer_id`) VALUES ('"
                                + questionId + "', '" + answerId + "')";
                        OfflineConnection.executeIUD(mapInsert);
                    }

                } else if (questionType == 2) {
                    
                    String tfStatusQuery = "SELECT * FROM `true_false_answer`";
                    ResultSet tfAnsRs = OfflineConnection.executeSearch(tfStatusQuery);
                    
                    int trueStatusId = 1;
                    int falseStatusId = 2;
                    
                    while(tfAnsRs.next()){
                        String tfString = tfAnsRs.getString("status");
                        if(tfString.equals("true")){
                            trueStatusId = tfAnsRs.getInt("id");
                        }else if(tfString.equals("false")){
                            falseStatusId = tfAnsRs.getInt("id");
                        }
                    }
                    
                    int tfStatus = q.isTrueOrFalse() ? trueStatusId : falseStatusId;

                    String tfInsert = "INSERT INTO `true_false_answer`(`status`) VALUES ('" + tfStatus + "')";
                    OfflineConnection.executeIUD(tfInsert);

                    int answerId = 0;
                    ResultSet tfRs = OfflineConnection.executeSearch("SELECT LAST_INSERT_ID() AS id");
                    if (tfRs.next()) {
                        answerId = tfRs.getInt("id");
                    }

                    String mapInsert = "INSERT INTO `question_ans_map`(`question_id`, `answer_id`) VALUES ('"
                            + questionId + "', '" + answerId + "')";
                    OfflineConnection.executeIUD(mapInsert);
                    
                } else if (questionType == 3) {
                    String shortAnsInsert = "INSERT INTO `short_answer`(`expected_answer`, `only_this_ans_is_correct`) VALUES ('"
                            + q.getCorrectAnswer().replace("'", "''") + "', '"
                            + (q.isOnlyThisAnsCorrect() ? 1 : 0) + "')";
                    OfflineConnection.executeIUD(shortAnsInsert);

                    int answerId = 0;
                    ResultSet sars = OfflineConnection.executeSearch("SELECT LAST_INSERT_ID() AS id");
                    if (sars.next()) {
                        answerId = sars.getInt("id");
                    }

                    String mapInsert = "INSERT INTO `question_ans_map`(`question_id`, `answer_id`) VALUES ('"
                            + questionId + "', '" + answerId + "')";
                    OfflineConnection.executeIUD(mapInsert);
                }
            }

            JOptionPane.showMessageDialog(null, "Quiz draft saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            home.resetCreateNewQuiz();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "An error occurred while saving quiz: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_saveDraftButtonActionPerformed

    private void timeLimitInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_timeLimitInputActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_timeLimitInputActionPerformed

    private void subjectInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_subjectInputActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_subjectInputActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addNewQuestionButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField quizTitleInput;
    private javax.swing.JComboBox<String> quizVisibilityInput;
    private javax.swing.JButton saveDraftButton;
    private javax.swing.JTextField subjectInput;
    private javax.swing.JTextField timeLimitInput;
    // End of variables declaration//GEN-END:variables
}
