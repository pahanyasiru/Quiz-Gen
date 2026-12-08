package lk.geniusgen.quizgen.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.CardLayout;
import java.awt.Color;
import javax.swing.JFrame;
import lk.geniusgen.quizgen.panels.CreateNewQuiz;
import lk.geniusgen.quizgen.panels.DashboardPanel;
import lk.geniusgen.quizgen.panels.ExplorePanel;
import lk.geniusgen.quizgen.panels.MyQuizzesPanel;
import lk.geniusgen.quizgen.panels.MyResultsPanel;
import lk.geniusgen.quizgen.panels.SettingsPanel;
import lk.geniusgen.quizgen.util.AppIconUtil;

public class Home extends javax.swing.JFrame {

    private DashboardPanel dashboardPanel;
    private CreateNewQuiz createNewQuiz;
    private MyQuizzesPanel myQuizzesPanel;
    private ExplorePanel explorePanel;
    private MyResultsPanel myResultsPanel;
    private SettingsPanel settingsPanel;
    private CardLayout panelLayout;
    
    public Home() {
        initComponents();
        init();
        loadPanels();
    }
    
    public void resetCreateNewQuiz(){
        this.panelSpace.remove(createNewQuiz);
        this.createNewQuiz = new CreateNewQuiz(this);
        panelSpace.add(createNewQuiz, "cnq");
        this.panelLayout.show(panelSpace , "d");
    }

    private void loadPanels(){
        if(panelLayout == null && panelSpace.getLayout() instanceof CardLayout){
            this.panelLayout = (CardLayout) panelSpace.getLayout();
        }
        
        this.dashboardPanel = new DashboardPanel();
        this.createNewQuiz = new CreateNewQuiz(this);
        this.myQuizzesPanel = new MyQuizzesPanel();
        this.explorePanel = new ExplorePanel();
        this.myResultsPanel = new MyResultsPanel();
        this.settingsPanel = new SettingsPanel();
        
        this.panelSpace.add(dashboardPanel , "d");
        this.panelSpace.add(createNewQuiz , "cnq");
        this.panelSpace.add(myQuizzesPanel , "mqp");
        this.panelSpace.add(explorePanel , "ep");
        this.panelSpace.add(myResultsPanel , "mrp");
        this.panelSpace.add(settingsPanel , "sp");
    }
    
    private void init() {
        
        AppIconUtil.applyIcon(this);
        
        dashboardBtn.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        exploreBtn.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        myQuizzesBtn.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        myResultsBtn.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        settingsBtn.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        
        searchInput.putClientProperty(FlatClientProperties.STYLE, "arc:12");
        searchInput.putClientProperty("JTextField.leadingIcon", new FlatSVGIcon("lk/geniusgen/quizgen/img/search.svg",
                20,20
        ));
        searchInput.putClientProperty("JTextField.placeholderText", "  Search quizzes...");
        newQuizBtn.putClientProperty(FlatClientProperties.STYLE, "arc:12");
        
        profileIcon.putClientProperty(FlatClientProperties.STYLE, "arc:300");
        dashboardBtn.setIcon(new FlatSVGIcon("lk/geniusgen/quizgen/img/home.svg",
                20,20
        ));
        myQuizzesBtn.setIcon(new FlatSVGIcon("lk/geniusgen/quizgen/img/myQuizzes.svg",
                20,20
        ));
        exploreBtn.setIcon(new FlatSVGIcon("lk/geniusgen/quizgen/img/explore.svg",
                20,20
        ));
        myResultsBtn.setIcon(new FlatSVGIcon("lk/geniusgen/quizgen/img/result.svg",
                20,20
        ));
        settingsBtn.setIcon(new FlatSVGIcon("lk/geniusgen/quizgen/img/settings.svg",
                20,20
        ));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        dashboardBtn = new javax.swing.JButton();
        myQuizzesBtn = new javax.swing.JButton();
        exploreBtn = new javax.swing.JButton();
        myResultsBtn = new javax.swing.JButton();
        settingsBtn = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        searchInput = new javax.swing.JTextField();
        newQuizBtn = new javax.swing.JButton();
        profileIcon = new javax.swing.JLabel();
        panelSpace = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quiz Gen");
        setExtendedState(6);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(250, 502));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 0, 0));
        jLabel1.setText("Quiz Genius");

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/geniusgen/quizgen/img/dashBoardLogo.png"))); // NOI18N
        jLabel2.setPreferredSize(new java.awt.Dimension(37, 37));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(33, Short.MAX_VALUE))
        );

        jPanel4.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        dashboardBtn.setBackground(new java.awt.Color(235, 235, 235));
        dashboardBtn.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        dashboardBtn.setForeground(new java.awt.Color(51, 51, 51));
        dashboardBtn.setText("Dashboard");
        dashboardBtn.setBorder(null);
        dashboardBtn.setBorderPainted(false);
        dashboardBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        dashboardBtn.setIconTextGap(13);
        dashboardBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboardBtnActionPerformed(evt);
            }
        });

        myQuizzesBtn.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        myQuizzesBtn.setForeground(new java.awt.Color(102, 102, 102));
        myQuizzesBtn.setText("My Quizzes");
        myQuizzesBtn.setBorder(null);
        myQuizzesBtn.setBorderPainted(false);
        myQuizzesBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        myQuizzesBtn.setIconTextGap(13);
        myQuizzesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myQuizzesBtnActionPerformed(evt);
            }
        });

        exploreBtn.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        exploreBtn.setForeground(new java.awt.Color(102, 102, 102));
        exploreBtn.setText("Explore");
        exploreBtn.setBorder(null);
        exploreBtn.setBorderPainted(false);
        exploreBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        exploreBtn.setIconTextGap(13);
        exploreBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exploreBtnActionPerformed(evt);
            }
        });

        myResultsBtn.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        myResultsBtn.setForeground(new java.awt.Color(102, 102, 102));
        myResultsBtn.setText("My Results");
        myResultsBtn.setBorder(null);
        myResultsBtn.setBorderPainted(false);
        myResultsBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        myResultsBtn.setIconTextGap(13);
        myResultsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myResultsBtnActionPerformed(evt);
            }
        });

        settingsBtn.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        settingsBtn.setForeground(new java.awt.Color(102, 102, 102));
        settingsBtn.setText("Settings");
        settingsBtn.setBorder(null);
        settingsBtn.setBorderPainted(false);
        settingsBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        settingsBtn.setIconTextGap(13);
        settingsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                settingsBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(dashboardBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(myQuizzesBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(exploreBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(myResultsBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(settingsBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(23, 23, 23))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(dashboardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(myQuizzesBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(exploreBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(myResultsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(settingsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(126, Short.MAX_VALUE))
        );

        jPanel4.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel4, java.awt.BorderLayout.LINE_START);

        jPanel2.setBackground(new java.awt.Color(239, 239, 239));
        jPanel2.setLayout(new java.awt.BorderLayout());

        searchInput.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        searchInput.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        searchInput.setMargin(new java.awt.Insets(2, 20, 2, 6));
        searchInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchInputActionPerformed(evt);
            }
        });

        newQuizBtn.setBackground(new java.awt.Color(153, 102, 0));
        newQuizBtn.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        newQuizBtn.setForeground(new java.awt.Color(255, 255, 255));
        newQuizBtn.setText("+ Create Quiz");
        newQuizBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newQuizBtnActionPerformed(evt);
            }
        });

        profileIcon.setBackground(new java.awt.Color(226, 214, 219));
        profileIcon.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        profileIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        profileIcon.setText("P");
        profileIcon.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        profileIcon.setOpaque(true);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(searchInput, javax.swing.GroupLayout.PREFERRED_SIZE, 357, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 93, Short.MAX_VALUE)
                .addComponent(newQuizBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(profileIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(newQuizBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(profileIcon, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE))
                .addGap(2, 2, 2))
            .addComponent(searchInput)
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );

        jPanel2.add(jPanel6, java.awt.BorderLayout.PAGE_START);

        panelSpace.setLayout(new java.awt.CardLayout());
        jPanel2.add(panelSpace, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel2, java.awt.BorderLayout.CENTER);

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
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }//GEN-LAST:event_formWindowOpened

    private void exploreBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exploreBtnActionPerformed
        dashboardBtn.setBackground(new Color (255,255,255));
        myQuizzesBtn.setBackground(new Color (255,255,255));
        exploreBtn.setBackground(new Color (235,235,235));
        myResultsBtn.setBackground(new Color (255,255,255));
        settingsBtn.setBackground(new Color (255,255,255));
        this.panelLayout.show(panelSpace , "ep");
    }//GEN-LAST:event_exploreBtnActionPerformed

    private void myResultsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myResultsBtnActionPerformed
        dashboardBtn.setBackground(new Color (255,255,255));
        myQuizzesBtn.setBackground(new Color (255,255,255));
        exploreBtn.setBackground(new Color (255,255,255));
        myResultsBtn.setBackground(new Color (235,235,235));
        settingsBtn.setBackground(new Color (255,255,255));
        this.panelLayout.show(panelSpace , "mrp");
    }//GEN-LAST:event_myResultsBtnActionPerformed

    private void settingsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_settingsBtnActionPerformed
        dashboardBtn.setBackground(new Color (255,255,255));
        myQuizzesBtn.setBackground(new Color (255,255,255));
        exploreBtn.setBackground(new Color (255,255,255));
        myResultsBtn.setBackground(new Color (255,255,255));
        settingsBtn.setBackground(new Color (235,235,235));
        if (settingsPanel != null) {
            settingsPanel.loadProfile();
        }
        this.panelLayout.show(panelSpace , "sp");
    }//GEN-LAST:event_settingsBtnActionPerformed

    private void myQuizzesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myQuizzesBtnActionPerformed
        dashboardBtn.setBackground(new Color (255,255,255));
        myQuizzesBtn.setBackground(new Color (235,235,235));
        exploreBtn.setBackground(new Color (255,255,255));
        myResultsBtn.setBackground(new Color (255,255,255));
        settingsBtn.setBackground(new Color (255,255,255));
        if (myQuizzesPanel != null) {
            myQuizzesPanel.loadRecentQuizzes();
            myQuizzesPanel.loadAllQuizzes();
        }
        this.panelLayout.show(panelSpace , "mqp");
    }//GEN-LAST:event_myQuizzesBtnActionPerformed

    private void searchInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchInputActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchInputActionPerformed

    private void newQuizBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newQuizBtnActionPerformed
        dashboardBtn.setBackground(new Color (235,235,235));
        myQuizzesBtn.setBackground(new Color (255,255,255));
        exploreBtn.setBackground(new Color (255,255,255));
        myResultsBtn.setBackground(new Color (255,255,255));
        settingsBtn.setBackground(new Color (255,255,255));
        this.panelLayout.show(panelSpace , "cnq");
    }//GEN-LAST:event_newQuizBtnActionPerformed

    private void dashboardBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardBtnActionPerformed
        dashboardBtn.setBackground(new Color (235,235,235));
        myQuizzesBtn.setBackground(new Color (255,255,255));
        exploreBtn.setBackground(new Color (255,255,255));
        myResultsBtn.setBackground(new Color (255,255,255));
        settingsBtn.setBackground(new Color (255,255,255));
        if (dashboardPanel != null) {
            dashboardPanel.loadRecentQuizzes();
            dashboardPanel.loadDashboardStats();
        }
        this.panelLayout.show(panelSpace , "d");
    }//GEN-LAST:event_dashboardBtnActionPerformed

    public static void main(String args[]) {
        FlatIntelliJLaf.setup();

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Home().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dashboardBtn;
    private javax.swing.JButton exploreBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JButton myQuizzesBtn;
    private javax.swing.JButton myResultsBtn;
    private javax.swing.JButton newQuizBtn;
    private javax.swing.JPanel panelSpace;
    private javax.swing.JLabel profileIcon;
    private javax.swing.JTextField searchInput;
    private javax.swing.JButton settingsBtn;
    // End of variables declaration//GEN-END:variables
}
