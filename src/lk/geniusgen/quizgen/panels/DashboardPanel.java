package lk.geniusgen.quizgen.panels;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import lk.geniusgen.quizgen.connection.OfflineConnection;
import lk.geniusgen.quizgen.gui.QuizPlayArea;

public class DashboardPanel extends javax.swing.JPanel {

    public DashboardPanel() {
        initComponents();
        init();
    }

    private void init() {

        quizzesCreatedCard.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        quizzesTakenCard.putClientProperty(FlatClientProperties.STYLE, "arc : 20");
        successRateCard.putClientProperty(FlatClientProperties.STYLE, "arc:20");

        quizzesCreatedIcon.setIcon(new FlatSVGIcon("lk/geniusgen/quizgen/img/quizzesCreated.svg", 64, 68));
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(16);

        loadDashboardStats();
        loadRecentQuizzes();
    }

    public void loadDashboardStats() {
        try {
            ResultSet rsCreated = OfflineConnection.executeSearch("SELECT COUNT(*) AS total FROM quiz");
            if (rsCreated.next()) {
                jLabel4.setText(String.valueOf(rsCreated.getInt("total")));
            }

            ResultSet rsTaken = OfflineConnection.executeSearch("SELECT COUNT(*) AS total FROM user_attempts_a_quiz");
            if (rsTaken.next()) {
                jLabel6.setText(String.valueOf(rsTaken.getInt("total")));
            }

            ResultSet rsAvg = OfflineConnection.executeSearch("SELECT AVG(score_percentage) AS avg_score FROM user_attempts_a_quiz");
            if (rsAvg.next()) {
                double avg = rsAvg.getDouble("avg_score");
                if (rsAvg.wasNull()) {
                    jLabel8.setText("0%");
                } else {
                    jLabel8.setText(Math.round(avg) + "%");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void loadRecentQuizzes() {
        try {
            jPanel9.removeAll();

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

            if (quizTitles.isEmpty()) {
                jPanel9.setLayout(new java.awt.BorderLayout());
                JLabel emptyLabel = new JLabel("No recently played quizzes yet.");
                emptyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
                emptyLabel.setForeground(new Color(150, 150, 150));
                emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
                emptyLabel.setPreferredSize(new Dimension(0, 100));
                jPanel9.add(emptyLabel, java.awt.BorderLayout.CENTER);
            } else {
                jPanel9.setLayout(new java.awt.GridLayout(0, 3, 15, 15));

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
                                JOptionPane.showMessageDialog(DashboardPanel.this,
                                        "This quiz does not have any questions yet.",
                                        "Empty Quiz", JOptionPane.WARNING_MESSAGE);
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
                                    loadDashboardStats();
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

                    jPanel9.add(myQuizzesCard);
                }
            }

            jPanel9.revalidate();
            jPanel9.repaint();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        quizzesCreatedCard = new javax.swing.JPanel();
        quizzesCreatedIcon = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        quizzesTakenCard = new javax.swing.JPanel();
        quizzesTakenIcon = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        successRateCard = new javax.swing.JPanel();
        successRateIcon = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();

        jScrollPane1.setBorder(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Welcome back, Pahan!");

        jLabel2.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Create a quiz , answer or check your reports now");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setLayout(new javax.swing.BoxLayout(jPanel4, javax.swing.BoxLayout.X_AXIS));

        jPanel5.setMaximumSize(new java.awt.Dimension(10000, 32767));
        jPanel5.setPreferredSize(new java.awt.Dimension(300, 100));

        quizzesCreatedCard.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Quizzes Created");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel4.setText("12");

        javax.swing.GroupLayout quizzesCreatedCardLayout = new javax.swing.GroupLayout(quizzesCreatedCard);
        quizzesCreatedCard.setLayout(quizzesCreatedCardLayout);
        quizzesCreatedCardLayout.setHorizontalGroup(
            quizzesCreatedCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(quizzesCreatedCardLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(quizzesCreatedIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(quizzesCreatedCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        quizzesCreatedCardLayout.setVerticalGroup(
            quizzesCreatedCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(quizzesCreatedCardLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(quizzesCreatedCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(quizzesCreatedIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(quizzesCreatedCardLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(quizzesCreatedCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(quizzesCreatedCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(jPanel5);

        jPanel6.setMaximumSize(new java.awt.Dimension(10000, 32767));
        jPanel6.setPreferredSize(new java.awt.Dimension(300, 100));

        quizzesTakenCard.setBackground(new java.awt.Color(255, 255, 255));
        quizzesTakenCard.setPreferredSize(new java.awt.Dimension(292, 154));

        quizzesTakenIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/geniusgen/quizgen/img/quizzesTaken.png"))); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Quizzes Taken");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel6.setText("38");

        javax.swing.GroupLayout quizzesTakenCardLayout = new javax.swing.GroupLayout(quizzesTakenCard);
        quizzesTakenCard.setLayout(quizzesTakenCardLayout);
        quizzesTakenCardLayout.setHorizontalGroup(
            quizzesTakenCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(quizzesTakenCardLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(quizzesTakenIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(quizzesTakenCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel5))
                .addContainerGap(69, Short.MAX_VALUE))
        );
        quizzesTakenCardLayout.setVerticalGroup(
            quizzesTakenCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(quizzesTakenCardLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(quizzesTakenCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(quizzesTakenIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(quizzesTakenCardLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6)))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(quizzesTakenCard, javax.swing.GroupLayout.DEFAULT_SIZE, 296, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(quizzesTakenCard, javax.swing.GroupLayout.DEFAULT_SIZE, 122, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(jPanel6);

        jPanel7.setMaximumSize(new java.awt.Dimension(10000, 32767));
        jPanel7.setPreferredSize(new java.awt.Dimension(300, 100));

        successRateCard.setBackground(new java.awt.Color(255, 255, 255));

        successRateIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/geniusgen/quizgen/img/progressPercentage.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Success Rate");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel8.setText("84%");

        javax.swing.GroupLayout successRateCardLayout = new javax.swing.GroupLayout(successRateCard);
        successRateCard.setLayout(successRateCardLayout);
        successRateCardLayout.setHorizontalGroup(
            successRateCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(successRateCardLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(successRateIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(successRateCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel7))
                .addContainerGap(81, Short.MAX_VALUE))
        );
        successRateCardLayout.setVerticalGroup(
            successRateCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(successRateCardLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(successRateCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(successRateIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(successRateCardLayout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel8)))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(successRateCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(successRateCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(jPanel7);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setText("My Recent Quizzes");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 159, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, 926, Short.MAX_VALUE)
                    .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 926, Short.MAX_VALUE))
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
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel quizzesCreatedCard;
    private javax.swing.JLabel quizzesCreatedIcon;
    private javax.swing.JPanel quizzesTakenCard;
    private javax.swing.JLabel quizzesTakenIcon;
    private javax.swing.JPanel successRateCard;
    private javax.swing.JLabel successRateIcon;
    // End of variables declaration//GEN-END:variables
}
