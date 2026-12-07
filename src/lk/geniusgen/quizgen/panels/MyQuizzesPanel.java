package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.JFrame;
import lk.geniusgen.quizgen.connection.OfflineConnection;
import lk.geniusgen.quizgen.gui.QuizPlayArea;

public class MyQuizzesPanel extends javax.swing.JPanel {

    public MyQuizzesPanel() {
        initComponents();
        init();
        loadRecentQuizzes();
        loadAllQuizzes();
    }

    private void init() {
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(16);
    }

    public void loadRecentQuizzes() {

        try {
            recentlyPlayedQuizzesArea.removeAll();

            Vector<String> quizTitles = new Vector<>();
            Vector<String> quizStats = new Vector<>();
            Vector<String> scorePercentages = new Vector<>();
            Vector<Integer> recentQuizIds = new Vector<>();
            Vector<Integer> recentQuizTimes = new Vector<>();
            Vector<Integer> recentQCounts = new Vector<>();

            ResultSet recentAttempts = OfflineConnection.executeSearch(
                    "SELECT u1.quiz_id, u1.score_percentage FROM user_attempts_a_quiz u1 INNER JOIN (SELECT quiz_id, MAX(id) AS max_id FROM user_attempts_a_quiz GROUP BY quiz_id) u2 ON u1.id = u2.max_id ORDER BY u1.end_time DESC LIMIT 6"
            );

            while (recentAttempts.next()) {
                int quizId = recentAttempts.getInt("quiz_id");
                String score = recentAttempts.getString("score_percentage");
                scorePercentages.add(score + "%");
                recentQuizIds.add(quizId);

                ResultSet quizData = OfflineConnection.executeSearch(
                        "SELECT `name`, `time` FROM `quiz` WHERE `id` = '" + quizId + "'"
                );

                if (quizData.next()) {
                    quizTitles.add(quizData.getString("name"));
                    recentQuizTimes.add(quizData.getInt("time"));
                } else {
                    quizTitles.add("Unknown Quiz");
                    recentQuizTimes.add(15);
                }

                ResultSet noOfQuestionsRS = OfflineConnection.executeSearch(
                        "SELECT COUNT(`id`) AS `question_count` FROM `question` WHERE `quiz_id` = '" + quizId + "'"
                );

                int count = 0;
                if (noOfQuestionsRS.next()) {
                    count = noOfQuestionsRS.getInt("question_count");
                    quizStats.add(count + " Questions");
                } else {
                    quizStats.add("0 Questions");
                }
                recentQCounts.add(count);
            }

            recentlyPlayedQuizzesArea.setLayout(new java.awt.GridLayout(0, 3, 15, 15));

            for (int i = 0; i < quizTitles.size(); i++) {
                JPanel myQuizzesCard = new JPanel();
                GridBagLayout myQuizzesLayout = new GridBagLayout();
                myQuizzesCard.setLayout(myQuizzesLayout);

                myQuizzesCard.setBackground(new Color(255, 255, 255));
                myQuizzesCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
                myQuizzesCard.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

                GridBagConstraints gbc = new GridBagConstraints();
                gbc.insets = new Insets(5, 5, 5, 5);
                gbc.anchor = GridBagConstraints.CENTER;
                gbc.fill = GridBagConstraints.HORIZONTAL;
                gbc.gridx = 0;

                gbc.gridy = 0;
                gbc.weighty = 0;
                JLabel quizThumbnail = new JLabel();
                Random rand = new Random();

                int r = 50 + rand.nextInt(151);
                int g = 50 + rand.nextInt(151);
                int b = 50 + rand.nextInt(151);

                Color randomColor = new Color(r, g, b);

                quizThumbnail.setBackground(randomColor);

                quizThumbnail.setText(scorePercentages.get(i));
                quizThumbnail.setForeground(Color.WHITE);
                quizThumbnail.setFont(new Font("MS UI Gothic", Font.BOLD, 36));
                quizThumbnail.setHorizontalAlignment(SwingConstants.CENTER);
                quizThumbnail.setVerticalAlignment(SwingConstants.CENTER);

                quizThumbnail.setOpaque(true);
                quizThumbnail.setPreferredSize(new Dimension(0, 160));
                quizThumbnail.putClientProperty(FlatClientProperties.STYLE, "arc: 10");
                myQuizzesCard.add(quizThumbnail, gbc);

                gbc.gridy = 1;
                JLabel quizTitle = new JLabel(quizTitles.get(i));
                quizTitle.setFont(new Font("Seoge UI Semibold", Font.BOLD, 20));
                gbc.weightx = 0.5;
                myQuizzesCard.add(quizTitle, gbc);

                gbc.gridy = 2;
                JLabel noOfQues = new JLabel(quizStats.get(i));
                noOfQues.setFont(new Font("Seoge UI Semibold", 0, 14));
                noOfQues.setForeground(new Color(102, 102, 102));
                gbc.weightx = 0.5;
                myQuizzesCard.add(noOfQues, gbc);

                gbc.gridy = 3;
                gbc.weighty = 1;
                myQuizzesCard.add(new JLabel(), gbc);

                gbc.gridy = 4;
                gbc.weighty = 0;
                gbc.fill = GridBagConstraints.HORIZONTAL;
                gbc.weightx = 1;

                JButton playButton = new JButton("Play Again");
                playButton.setFont(new Font("Seoge UI Semibold", 1, 17));

                playButton.putClientProperty("FlatLaf.style", "arc: 15");
                playButton.setBackground(new Color(224, 231, 240));
                playButton.setForeground(new Color(67, 56, 202));
                playButton.setBorderPainted(false);
                gbc.ipady = 16;

                final int recentIdx = i;
                playButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        int qCount = recentQCounts.get(recentIdx);
                        if (qCount <= 0) {
                            javax.swing.JOptionPane.showMessageDialog(MyQuizzesPanel.this,
                                    "This quiz does not have any questions yet.",
                                    "Empty Quiz", javax.swing.JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        QuizPlayArea playArea = new QuizPlayArea(
                                recentQuizIds.get(recentIdx),
                                quizTitles.get(recentIdx),
                                recentQuizTimes.get(recentIdx),
                                qCount
                        );

                        playArea.addWindowListener(new java.awt.event.WindowAdapter() {
                            @Override
                            public void windowClosed(java.awt.event.WindowEvent e) {
                                loadRecentQuizzes();
                            }
                        });

                        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                        playArea.setBounds(0, 0, screenSize.width, screenSize.height);
                        playArea.setExtendedState(JFrame.MAXIMIZED_BOTH);
                        playArea.setVisible(true);
                        playArea.toFront();
                        playArea.requestFocus();
                    }
                });

                myQuizzesCard.add(playButton, gbc);

                recentlyPlayedQuizzesArea.add(myQuizzesCard);
            }

            recentlyPlayedQuizzesArea.revalidate();
            recentlyPlayedQuizzesArea.repaint();

        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }
    }

    public void loadAllQuizzes() {

        try {
            allQuizzesDisplayArea.removeAll();

            Vector<String> quizTitles = new Vector<>();
            Vector<String> noOfQuestions = new Vector<>();
            Vector<String> subjects = new Vector<>();
            Vector<Integer> quizIds = new Vector<>();
            Vector<Integer> quizTimes = new Vector<>();

            ResultSet allQuizzes = OfflineConnection.executeSearch("SELECT * FROM `quiz` ORDER BY `added_time` DESC");
            while (allQuizzes.next()) {
                quizTitles.add(allQuizzes.getString("name"));
                subjects.add(allQuizzes.getString("subject"));
                int quizId = allQuizzes.getInt("id");
                int quizTime = allQuizzes.getInt("time");
                quizIds.add(quizId);
                quizTimes.add(quizTime);

                ResultSet noOfQuestionsRS = OfflineConnection.executeSearch(
                        "SELECT COUNT(`id`) AS `question_count` FROM `question` WHERE `quiz_id` = '" + quizId + "'"
                );

                if (noOfQuestionsRS.next()) {
                    noOfQuestions.add(noOfQuestionsRS.getString("question_count"));
                } else {
                    noOfQuestions.add("0");
                }
            }

            allQuizzesDisplayArea.setLayout(new java.awt.GridLayout(0, 3, 15, 15));

            for (int i = 0; i < quizTitles.size(); i++) {
                JPanel myQuizzesCard = new JPanel();
                GridBagLayout myQuizzesLayout = new GridBagLayout();
                myQuizzesCard.setLayout(myQuizzesLayout);

                myQuizzesCard.setBackground(new Color(255, 255, 255));
                myQuizzesCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
                myQuizzesCard.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

                GridBagConstraints gbc = new GridBagConstraints();
                gbc.insets = new Insets(5, 5, 5, 5);
                gbc.anchor = GridBagConstraints.CENTER;
                gbc.fill = GridBagConstraints.HORIZONTAL;
                gbc.gridx = 0;

                gbc.gridy = 0;
                gbc.weighty = 0;
                JLabel quizThumbnail = new JLabel();
                Random rand = new Random();

                int r = 50 + rand.nextInt(151);
                int g = 50 + rand.nextInt(151);
                int b = 50 + rand.nextInt(151);

                Color randomColor = new Color(r, g, b);

                quizThumbnail.setBackground(randomColor);

                quizThumbnail.setText(subjects.get(i));
                quizThumbnail.setForeground(Color.WHITE);
                quizThumbnail.setFont(new Font("MS UI Gothic", Font.BOLD, 36));
                quizThumbnail.setHorizontalAlignment(SwingConstants.CENTER);
                quizThumbnail.setVerticalAlignment(SwingConstants.CENTER);

                quizThumbnail.setOpaque(true);
                quizThumbnail.setPreferredSize(new Dimension(0, 160));
                quizThumbnail.putClientProperty(FlatClientProperties.STYLE, "arc: 10");
                myQuizzesCard.add(quizThumbnail, gbc);

                gbc.gridy = 1;
                JLabel quizTitle = new JLabel(quizTitles.get(i));
                quizTitle.setFont(new Font("Seoge UI Semibold", Font.BOLD, 20));
                gbc.weightx = 0.5;
                myQuizzesCard.add(quizTitle, gbc);

                gbc.gridy = 2;
                String qCount = noOfQuestions.get(i);
                JLabel noOfQues = new JLabel(qCount + " Questions");
                noOfQues.setFont(new Font("Seoge UI Semibold", 0, 14));
                noOfQues.setForeground(new Color(102, 102, 102));
                gbc.weightx = 0.5;
                myQuizzesCard.add(noOfQues, gbc);

                gbc.gridy = 3;
                gbc.weighty = 1;
                myQuizzesCard.add(new JLabel(), gbc);

                gbc.gridy = 4;
                gbc.weighty = 0;
                gbc.fill = GridBagConstraints.HORIZONTAL;
                gbc.weightx = 1;

                JButton playButton = new JButton("Play");
                final int quizIndex = i;
                
                playButton.addActionListener(new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent e){
                        
                        int noOfQuestions2 = Integer.parseInt(qCount);
                        if (noOfQuestions2 <= 0) {
                            javax.swing.JOptionPane.showMessageDialog(MyQuizzesPanel.this,
                                    "This quiz does not have any questions yet.",
                                    "Empty Quiz", javax.swing.JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        int quizId2 = quizIds.get(quizIndex);
                        String quizName2 = quizTitles.get(quizIndex);
                        int quizTime2 = quizTimes.get(quizIndex);
                        
                        QuizPlayArea playArea = new QuizPlayArea(
                                quizId2,
                                quizName2, quizTime2,
                                noOfQuestions2
                        );

                        playArea.addWindowListener(new java.awt.event.WindowAdapter() {
                            @Override
                            public void windowClosed(java.awt.event.WindowEvent e) {
                                loadRecentQuizzes();
                            }
                        });

                        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                        playArea.setBounds(0, 0, screenSize.width, screenSize.height);
                        playArea.setExtendedState(JFrame.MAXIMIZED_BOTH);
                        playArea.setVisible(true);
                        playArea.toFront();
                        playArea.requestFocus();
                    }
                });

                playButton.setFont(new Font("Seoge UI Semibold", 1, 17));

                playButton.putClientProperty("FlatLaf.style", "arc: 15");
                playButton.setBackground(new Color(224, 231, 240));
                playButton.setForeground(new Color(67, 56, 202));
                playButton.setBorderPainted(false);
                gbc.ipady = 16;
                myQuizzesCard.add(playButton, gbc);

                allQuizzesDisplayArea.add(myQuizzesCard);
            }

            allQuizzesDisplayArea.revalidate();
            allQuizzesDisplayArea.repaint();

        } catch (SQLException e) {

            e.printStackTrace();
            return;

        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        recentlyPlayedQuizzesArea = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        allQuizzesDisplayArea = new javax.swing.JPanel();

        jScrollPane1.setBorder(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("My Quizzes");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setText("Recently Played");

        javax.swing.GroupLayout recentlyPlayedQuizzesAreaLayout = new javax.swing.GroupLayout(recentlyPlayedQuizzesArea);
        recentlyPlayedQuizzesArea.setLayout(recentlyPlayedQuizzesAreaLayout);
        recentlyPlayedQuizzesAreaLayout.setHorizontalGroup(
            recentlyPlayedQuizzesAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        recentlyPlayedQuizzesAreaLayout.setVerticalGroup(
            recentlyPlayedQuizzesAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 171, Short.MAX_VALUE)
        );

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel10.setText("All Quizzes");

        javax.swing.GroupLayout allQuizzesDisplayAreaLayout = new javax.swing.GroupLayout(allQuizzesDisplayArea);
        allQuizzesDisplayArea.setLayout(allQuizzesDisplayAreaLayout);
        allQuizzesDisplayAreaLayout.setHorizontalGroup(
            allQuizzesDisplayAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        allQuizzesDisplayAreaLayout.setVerticalGroup(
            allQuizzesDisplayAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 159, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(jLabel1)
                    .addComponent(jLabel10))
                .addContainerGap(728, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(recentlyPlayedQuizzesArea, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(allQuizzesDisplayArea, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(recentlyPlayedQuizzesArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jLabel10)
                .addGap(24, 24, 24)
                .addComponent(allQuizzesDisplayArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jScrollPane1.setViewportView(jPanel2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 914, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 532, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel allQuizzesDisplayArea;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel recentlyPlayedQuizzesArea;
    // End of variables declaration//GEN-END:variables
}
