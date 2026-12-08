package lk.geniusgen.quizgen.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.Timer;
import lk.geniusgen.quizgen.connection.OfflineConnection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import lk.geniusgen.quizgen.entity.Question;
import lk.geniusgen.quizgen.panels.PlayAreaMCQ;
import lk.geniusgen.quizgen.panels.PlayAreaShortAns;
import lk.geniusgen.quizgen.panels.PlayAreaTrueFalse;
import lk.geniusgen.quizgen.panels.QuizFinished;
import lk.geniusgen.quizgen.util.AppIconUtil;
import lk.geniusgen.quizgen.util.AppLogger;

public class QuizPlayArea extends javax.swing.JFrame {

    private int quizId;
    private String quizName;
    private int quizTime;
    private Timer timer;
    private int allQuestions;
    private int remainingSeconds;
    private int currentQuestionIndex = 0;
    private CardLayout questionPanelLayout;
    private List<Question> questions = new ArrayList<>();
    private List<javax.swing.JPanel> questionPanels = new ArrayList<>();
    private boolean isSubmitted = false;

    public QuizPlayArea(int quizId, String quizName, int quizTime, int allQuestions) {

        AppIconUtil.applyIcon(this);

        setUndecorated(true);
        setResizable(false);

        initComponents();

        java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        setBounds(0, 0, screenSize.width, screenSize.height);
        setSize(screenSize);
        setPreferredSize(screenSize);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);

        this.quizId = quizId;
        this.quizName = quizName;
        this.quizTime = quizTime;
        this.allQuestions = allQuestions;

        init();
        addQuestions();
    }

    private void addQuestions() {
        new Thread(() -> {
            List<Question> questionSet = fetchQuestions();
            SwingUtilities.invokeLater(() -> loadQuestions(questionSet));
        }).start();
    }

    private List<Question> fetchQuestions() {

        List<Question> questionList = new ArrayList<>();

        try {
            String query = "SELECT q.id, q.question, q.question_type_id, qt.question_type "
                    + "FROM question q "
                    + "INNER JOIN question_type qt ON q.question_type_id = qt.id "
                    + "WHERE q.quiz_id = '" + this.quizId + "' ORDER BY q.id ASC;";

            ResultSet rs = OfflineConnection.executeSearch(query);

            while (rs.next()) {
                int questionId = rs.getInt("id");
                String questionText = rs.getString("question");
                int typeId = rs.getInt("question_type_id");
                String questionType = rs.getString("question_type");

                Question q = new Question();
                q.setQuestionId(questionId);
                q.setQuestion(questionText);

                if (typeId == 1 || "MCQ".equalsIgnoreCase(questionType) || "Multiple Choise".equalsIgnoreCase(questionType) || "Multiple Choice".equalsIgnoreCase(questionType)) {

                    q.setQuestionType(1);
                    Vector<String> options = new Vector<>();

                    String optionQuery = "SELECT mcq_answers.id AS mid, mcq_answers.mcq_option, mcq_answers.is_correct FROM question_ans_map "
                            + "INNER JOIN mcq_answers ON mcq_answers.id = question_ans_map.answer_id "
                            + "WHERE question_ans_map.question_id = '" + questionId + "' ORDER BY mcq_answers.id ASC";

                    ResultSet optionRs = OfflineConnection.executeSearch(optionQuery);

                    while (optionRs.next()) {
                        String option = optionRs.getString("mcq_option");
                        options.add(option);
                        if (optionRs.getBoolean("is_correct")) {
                            q.setCorrectAnswer(option);
                            q.setMcqCorrectAnswerId(optionRs.getInt("mid"));
                        }
                    }
                    q.setOptions(options);

                } else if (typeId == 2 || "True / False".equalsIgnoreCase(questionType) || "True/False".equalsIgnoreCase(questionType)) {

                    q.setQuestionType(2);

                    String tfAnsQuery = "SELECT * FROM `question_ans_map`"
                            + " INNER JOIN `true_false_answer` ON true_false_answer.id = question_ans_map.answer_id"
                            + " WHERE question_ans_map.question_id = '" + questionId + "'";
                    ResultSet tfAnsRs = OfflineConnection.executeSearch(tfAnsQuery);

                    boolean tfAnsStatus = false;

                    if (tfAnsRs.next()) {
                        tfAnsStatus = tfAnsRs.getBoolean("status");
                    }

                    q.setTrueOrFalse(tfAnsStatus);

                } else if (typeId == 3 || "Short Answer".equalsIgnoreCase(questionType)) {

                    q.setQuestionType(3);

                    String shortAnsQuery = "SELECT * FROM `question_ans_map` "
                            + "INNER JOIN `short_answer` ON short_answer.id = question_ans_map.answer_id "
                            + "WHERE question_ans_map.question_id = '" + questionId + "'";
                    ResultSet correctAnsRs = OfflineConnection.executeSearch(shortAnsQuery);

                    String correctAns = null;
                    boolean onlyThisAnsCorrectBool = false;

                    if (correctAnsRs.next()) {
                        correctAns = correctAnsRs.getString("expected_answer");
                        onlyThisAnsCorrectBool = correctAnsRs.getBoolean("only_this_ans_is_correct");
                    }

                    q.setCorrectAnswer(correctAns);
                    q.setOnlyThisAnsCorrect(onlyThisAnsCorrectBool);

                }

                questionList.add(q);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return questionList;
    }

    private void loadQuestions(List<Question> questionSet) {
        this.questionPanelLayout = (CardLayout) questionPanel.getLayout();
        this.questionPanel.removeAll();
        this.questionPanels.clear();
        this.questions.clear();

        if (questionSet == null || questionSet.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No questions found for this quiz.",
                    "Empty Quiz",
                    JOptionPane.INFORMATION_MESSAGE);
            exitFullScreen();
            dispose();
            return;
        }

        this.questions.addAll(questionSet);
        this.allQuestions = questionSet.size();
        this.currentQuestionIndex = 0;

        quizProgressBar.setMinimum(0);
        quizProgressBar.setMaximum(allQuestions);
        quizProgressBar.setValue(1);

        for (int i = 0; i < questionSet.size(); i++) {
            Question q = questionSet.get(i);
            String panelName = "q_" + i;

            switch (q.getQuestionType()) {
                case 1:
                    PlayAreaMCQ mcqPanel = new PlayAreaMCQ(
                            i + 1,
                            q.getQuestion(),
                            q.getOptions(),
                            q.getMcqCorrectAnswerId(),
                            allQuestions
                    );
                    mcqPanel.setCorrectAnswerText(q.getCorrectAnswer());
                    mcqPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
                    questionPanel.add(mcqPanel, panelName);
                    questionPanels.add(mcqPanel);
                    break;

                case 2:
                    PlayAreaTrueFalse tfPanel = new PlayAreaTrueFalse(
                            i + 1,
                            q.getQuestion(),
                            q.isTrueOrFalse(),
                            allQuestions
                    );
                    tfPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
                    questionPanel.add(tfPanel, panelName);
                    questionPanels.add(tfPanel);
                    break;

                case 3:
                    PlayAreaShortAns saPanel = new PlayAreaShortAns(
                            i + 1,
                            q.getQuestion(),
                            q.getCorrectAnswer(),
                            allQuestions
                    );
                    saPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
                    questionPanel.add(saPanel, panelName);
                    questionPanels.add(saPanel);
                    break;
            }
        }

        questionPanel.revalidate();
        questionPanel.repaint();

        questionPanelLayout.show(questionPanel, "q_0");

        previousBtn.setEnabled(false);
        if (allQuestions <= 1) {
            nextBtn.setText("Finish");
        } else {
            nextBtn.setText("Next");
        }
    }

    private void setTimer() {
        this.remainingSeconds = quizTime * 60;

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (remainingSeconds > 0) {
                    remainingSeconds--;
                    int minutes = remainingSeconds / 60;
                    int seconds = remainingSeconds % 60;

                    String time = String.format("%02d:%02d", minutes, seconds);
                    timerText.setText(time);
                } else {
                    timer.stop();
                    timerText.setText("00:00");
                    JOptionPane.showMessageDialog(QuizPlayArea.this,
                            "Time is up! Submitting your answers.",
                            "Time's Up", JOptionPane.WARNING_MESSAGE);
                    submitQuiz();
                }
            }
        });

        timer.start();
    }

    private void init() {

        quizProgressBar.putClientProperty(FlatClientProperties.STYLE, "arc : 20");
        clockPanel.putClientProperty(FlatClientProperties.STYLE, "arc : 20");
        previousBtn.putClientProperty(FlatClientProperties.STYLE, "arc : 20");
        nextBtn.putClientProperty(FlatClientProperties.STYLE, "arc : 20");
        jPanel4.putClientProperty(FlatClientProperties.STYLE, "arc : 20");
        jPanel7.putClientProperty(FlatClientProperties.STYLE, "arc : 20");
        jPanel6.putClientProperty(FlatClientProperties.STYLE, "arc : 20");
        questionPanel.putClientProperty(FlatClientProperties.STYLE, "arc : 20");

        FlatSVGIcon.ColorFilter colorFilter = new FlatSVGIcon.ColorFilter();
        colorFilter.add(Color.BLACK, new Color(212, 175, 55));

        FlatSVGIcon icon = new FlatSVGIcon("lk/geniusgen/quizgen/img/stopWatch.svg", 27, 27);
        icon.setColorFilter(colorFilter);
        timerIcon.setIcon(icon);

        quizNameLabel.setText(quizName);
        timerText.setText(String.format("%02d:00", quizTime));

        setTimer();

        Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        setBounds(0, 0, screenSize.width, screenSize.height);
        setSize(screenSize);
        setPreferredSize(screenSize);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);

        previousBtn.setFocusPainted(false);
        nextBtn.setFocusPainted(false);

        jPanel5.removeAll();
        jPanel5.setLayout(new java.awt.BorderLayout(15, 0));
        previousBtn.setPreferredSize(new java.awt.Dimension(120, 48));
        nextBtn.setPreferredSize(new java.awt.Dimension(120, 48));
        jPanel5.add(previousBtn, java.awt.BorderLayout.WEST);
        jPanel5.add(nextBtn, java.awt.BorderLayout.EAST);

        getRootPane().registerKeyboardAction(
                e -> confirmExit(),
                javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        quizProgressBar.setMinimum(0);
        quizProgressBar.setMaximum(allQuestions);

        if (allQuestions <= 1) {
            previousBtn.setEnabled(false);
            nextBtn.setText("Finish");
        } else {
            previousBtn.setEnabled(false);
            nextBtn.setText("Next");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        quizNameLabel = new javax.swing.JLabel();
        quizProgressBar = new javax.swing.JProgressBar();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        clockPanel = new javax.swing.JPanel();
        timerText = new javax.swing.JLabel();
        timerIcon = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        questionPanel = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        nextBtn = new javax.swing.JButton();
        previousBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(249, 247, 241));

        quizNameLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 28)); // NOI18N
        quizNameLabel.setText("Quiz Name");

        quizProgressBar.setForeground(new java.awt.Color(122, 92, 64));
        quizProgressBar.setValue(1);

        jPanel2.setBackground(new java.awt.Color(249, 247, 241));
        jPanel2.setPreferredSize(new java.awt.Dimension(160, 0));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 160, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel3.setBackground(new java.awt.Color(249, 247, 241));
        jPanel3.setPreferredSize(new java.awt.Dimension(160, 0));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 160, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        clockPanel.setBackground(new java.awt.Color(255, 255, 255));

        timerText.setFont(new java.awt.Font("Segoe UI Semibold", 1, 28)); // NOI18N
        timerText.setText("00:00");

        javax.swing.GroupLayout clockPanelLayout = new javax.swing.GroupLayout(clockPanel);
        clockPanel.setLayout(clockPanelLayout);
        clockPanelLayout.setHorizontalGroup(
            clockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, clockPanelLayout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(timerIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(timerText)
                .addGap(18, 18, 18))
        );
        clockPanelLayout.setVerticalGroup(
            clockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(timerText, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
            .addComponent(timerIcon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel4.setBackground(new java.awt.Color(249, 247, 241));

        jPanel6.setBackground(new java.awt.Color(249, 247, 241));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        questionPanel.setBackground(new java.awt.Color(255, 255, 255));
        questionPanel.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(questionPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(questionPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel5.setBackground(new java.awt.Color(249, 247, 241));

        nextBtn.setBackground(new java.awt.Color(102, 51, 0));
        nextBtn.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        nextBtn.setForeground(new java.awt.Color(255, 255, 255));
        nextBtn.setText("Next");
        nextBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextBtnActionPerformed(evt);
            }
        });

        previousBtn.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        previousBtn.setForeground(new java.awt.Color(102, 51, 0));
        previousBtn.setText("Previous");
        previousBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                previousBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addComponent(previousBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(nextBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(previousBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)
                    .addComponent(nextBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(quizNameLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(clockPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(quizProgressBar, javax.swing.GroupLayout.DEFAULT_SIZE, 761, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 607, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 607, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(quizNameLabel)
                    .addComponent(clockPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(quizProgressBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void nextBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if ("Finish".equalsIgnoreCase(nextBtn.getText())) {
            submitQuiz();
            return;
        }

        if (currentQuestionIndex < allQuestions - 1) {
            currentQuestionIndex++;
            questionPanelLayout.show(questionPanel, "q_" + currentQuestionIndex);
            quizProgressBar.setValue(currentQuestionIndex + 1);
            previousBtn.setEnabled(true);
        }

        if (currentQuestionIndex == allQuestions - 1) {
            nextBtn.setText("Finish");
        }
    }

    private void previousBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (currentQuestionIndex > 0) {
            currentQuestionIndex--;
            questionPanelLayout.show(questionPanel, "q_" + currentQuestionIndex);
            quizProgressBar.setValue(currentQuestionIndex + 1);
            nextBtn.setText("Next");
        }

        if (currentQuestionIndex == 0) {
            previousBtn.setEnabled(false);
        }
    }

    private void confirmExit() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to quit the quiz? Your progress will not be saved.",
                "Quit Quiz",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (choice == JOptionPane.YES_OPTION) {
            if (timer != null) {
                timer.stop();
            }
            exitFullScreen();
            dispose();
        }
    }

    private void exitFullScreen() {
        try {
            GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
            GraphicsDevice device = env.getDefaultScreenDevice();
            if (device.getFullScreenWindow() == this) {
                device.setFullScreenWindow(null);
            }
        } catch (Exception ignored) {
        }
    }

    private void submitQuiz() {
        if (isSubmitted) {
            return;
        }
        isSubmitted = true;

        if (timer != null) {
            timer.stop();
        }

        int correctCount = 0;
        int totalQuestions = questions.size();

        for (int i = 0; i < questionPanels.size(); i++) {
            javax.swing.JPanel panel = questionPanels.get(i);
            boolean correct = false;
            if (panel instanceof PlayAreaMCQ) {
                correct = ((PlayAreaMCQ) panel).isCorrect();
            } else if (panel instanceof PlayAreaTrueFalse) {
                correct = ((PlayAreaTrueFalse) panel).isCorrect();
            } else if (panel instanceof PlayAreaShortAns) {
                correct = ((PlayAreaShortAns) panel).isCorrect();
            }
            if (correct) {
                correctCount++;
            }
        }

        int scorePercentage = calculateScorePercentage(correctCount, totalQuestions);
        int attemptId = 0;

        List<Map<String, ?>> paperRows = new ArrayList<>();
        for (int i = 0; i < questions.size() && i < questionPanels.size(); i++) {
            Question q = questions.get(i);
            javax.swing.JPanel panel = questionPanels.get(i);
            boolean correct = false;
            String userAns = "";
            if (panel instanceof PlayAreaMCQ) {
                PlayAreaMCQ mcq = (PlayAreaMCQ) panel;
                correct = mcq.isCorrect();
                userAns = mcq.getSelectedAnswer();
            } else if (panel instanceof PlayAreaTrueFalse) {
                PlayAreaTrueFalse tf = (PlayAreaTrueFalse) panel;
                correct = tf.isCorrect();
                userAns = tf.getSelectedAnswerText();
            } else if (panel instanceof PlayAreaShortAns) {
                PlayAreaShortAns sa = (PlayAreaShortAns) panel;
                correct = sa.isCorrect();
                userAns = sa.getSelectedAnswer();
            }
            if (userAns == null || userAns.isBlank()) {
                userAns = "(Not answered)";
            }

            String correctAnsText = "";
            if (!correct) {
                if (q.getQuestionType() == 2) {
                    correctAnsText = q.isTrueOrFalse() ? "True" : "False";
                } else if (q.getCorrectAnswer() != null) {
                    correctAnsText = q.getCorrectAnswer();
                }
            }

            Map<String, Object> row = new HashMap<>();
            row.put("qno", String.valueOf(i + 1));
            row.put("question", q.getQuestion());
            row.put("answer", userAns);
            row.put("correctness", correct ? "Correct" : "Wrong");
            row.put("correct_ans", correctAnsText);
            paperRows.add(row);
        }

        try {
            int userId = 2;
            ResultSet uRs = OfflineConnection.executeSearch("SELECT `id` FROM `offline_user` LIMIT 1");
            if (uRs.next()) {
                userId = uRs.getInt("id");
            }

            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            java.time.format.DateTimeFormatter dtf = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String endTimeStr = now.format(dtf);
            String startTimeStr = now.minusSeconds(Math.max(0, (quizTime * 60) - remainingSeconds)).format(dtf);

            String attemptInsert = "INSERT INTO `user_attempts_a_quiz` (`offline_user_id`, `quiz_id`, `start_time`, `end_time`, `score_percentage`) "
                    + "VALUES ('" + userId + "', '" + quizId + "', '" + startTimeStr + "', '" + endTimeStr + "', '" + scorePercentage + "')";
            OfflineConnection.executeIUD(attemptInsert);

            ResultSet attemptRs = OfflineConnection.executeSearch("SELECT LAST_INSERT_ID() AS id");
            if (attemptRs.next()) {
                attemptId = attemptRs.getInt("id");
            }

            if (attemptId > 0) {
                for (int i = 0; i < questions.size() && i < questionPanels.size(); i++) {
                    Question q = questions.get(i);
                    javax.swing.JPanel panel = questionPanels.get(i);
                    String userAns = "";
                    if (panel instanceof PlayAreaMCQ) {
                        userAns = ((PlayAreaMCQ) panel).getSelectedAnswer();
                    } else if (panel instanceof PlayAreaTrueFalse) {
                        userAns = ((PlayAreaTrueFalse) panel).getSelectedAnswerText();
                    } else if (panel instanceof PlayAreaShortAns) {
                        userAns = ((PlayAreaShortAns) panel).getSelectedAnswer();
                    }
                    if (userAns == null) {
                        userAns = "";
                    }
                    userAns = userAns.replace("'", "''");

                    String ansInsert = "INSERT INTO `user_submit_answer` (`question_id`, `user_answer`, `user_attempts_a_quiz_id`) "
                            + "VALUES ('" + q.getQuestionId() + "', '" + userAns + "', '" + attemptId + "')";
                    OfflineConnection.executeIUD(ansInsert);
                }
            }
        } catch (SQLException ex) {
            AppLogger.logError("Failed to save quiz attempt for quizId=" + quizId, ex);
            ex.printStackTrace();
        }

        AppLogger.logInfo("Quiz submitted: " + quizName + " - Score: " + scorePercentage + "% (" + correctCount + "/" + totalQuestions + ")");

        QuizFinished resultPanel = new QuizFinished(
                this, attemptId, quizName, scorePercentage, correctCount, totalQuestions, paperRows
        );
        questionPanel.add(resultPanel, "result");
        questionPanelLayout.show(questionPanel, "result");

        nextBtn.setVisible(false);
        previousBtn.setVisible(false);
    }

    public static int calculateScorePercentage(int correctCount, int totalQuestions) {
        return (totalQuestions > 0) ? (int) Math.round(((double) correctCount / totalQuestions) * 100) : 0;
    }

    public void closePlayArea() {
        exitFullScreen();
        dispose();
    }

    public static void main(String args[]) {
        FlatIntelliJLaf.setup();

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {

                QuizPlayArea frame = new QuizPlayArea(0, "Sample Quiz", 15, 1000);
                java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
                frame.setBounds(0, 0, screenSize.width, screenSize.height);
                frame.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
                frame.setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel clockPanel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JButton nextBtn;
    private javax.swing.JButton previousBtn;
    private javax.swing.JPanel questionPanel;
    private javax.swing.JLabel quizNameLabel;
    private javax.swing.JProgressBar quizProgressBar;
    private javax.swing.JLabel timerIcon;
    private javax.swing.JLabel timerText;
    // End of variables declaration//GEN-END:variables
}
