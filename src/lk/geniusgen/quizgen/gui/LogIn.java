package lk.geniusgen.quizgen.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatIntelliJLaf;
import java.awt.CardLayout;
import lk.geniusgen.quizgen.panels.AddSecurityQuestion;
import lk.geniusgen.quizgen.panels.LogInPanel;
import lk.geniusgen.quizgen.panels.SignUpPanel;
import static lk.geniusgen.quizgen.util.AppIconUtil.applyIcon;

public class LogIn extends javax.swing.JFrame {

    private CardLayout panelSpaceLayout;
    private LogInPanel logInPanel;
    private SignUpPanel signUpPanel;
    private AddSecurityQuestion addSecurityQuestion;
    
    public LogIn() {
        initComponents();
        init();
        loadPanels();
        updateComponents();
    }

    public void showPanel(String panelName, String userEmail) {
        addSecurityQuestion = new AddSecurityQuestion(userEmail, this);
        logInPanelSpace.add(addSecurityQuestion, panelName);
        panelSpaceLayout.show(logInPanelSpace, panelName);
    }
    private void init() {
        applyIcon(this);
    }

    private void updateComponents() {
        buttonBg.putClientProperty(FlatClientProperties.STYLE, "arc : 250");
        logInButton.putClientProperty(FlatClientProperties.STYLE, "arc : 250");
        logInButton.setFocusPainted(false);
        signUpButton.putClientProperty(FlatClientProperties.STYLE, "arc : 250");
        signUpButton.setFocusPainted(false);
    }

    private void loadPanels() {
        if (panelSpaceLayout == null && logInPanelSpace.getLayout() instanceof CardLayout) {
            this.panelSpaceLayout = (CardLayout) logInPanelSpace.getLayout();
        }

        this.logInPanel = new LogInPanel(this);
        this.signUpPanel = new SignUpPanel(this);

        this.logInPanelSpace.add(logInPanel, "lp");
        this.logInPanelSpace.add(signUpPanel, "sp");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        buttonBg = new javax.swing.JPanel();
        logInButton = new javax.swing.JButton();
        signUpButton = new javax.swing.JButton();
        logInPanelSpace = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/geniusgen/quizgen/img/loginScreenImage.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 20, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        buttonBg.setBackground(new java.awt.Color(204, 204, 204));

        logInButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        logInButton.setText("Log In");
        logInButton.setBorder(null);
        logInButton.setBorderPainted(false);
        logInButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logInButtonActionPerformed(evt);
            }
        });

        signUpButton.setBackground(new java.awt.Color(204, 204, 204));
        signUpButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        signUpButton.setForeground(new java.awt.Color(102, 102, 102));
        signUpButton.setText("Sign Up ");
        signUpButton.setBorder(null);
        signUpButton.setBorderPainted(false);
        signUpButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signUpButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout buttonBgLayout = new javax.swing.GroupLayout(buttonBg);
        buttonBg.setLayout(buttonBgLayout);
        buttonBgLayout.setHorizontalGroup(
            buttonBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(buttonBgLayout.createSequentialGroup()
                .addComponent(logInButton, javax.swing.GroupLayout.DEFAULT_SIZE, 126, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(signUpButton, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        buttonBgLayout.setVerticalGroup(
            buttonBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(signUpButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
            .addComponent(logInButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        logInPanelSpace.setBackground(new java.awt.Color(255, 255, 255));
        logInPanelSpace.setPreferredSize(new java.awt.Dimension(374, 342));
        logInPanelSpace.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(logInPanelSpace, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(17, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(buttonBg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(58, 58, 58))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 26, Short.MAX_VALUE)
                .addComponent(buttonBg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(logInPanelSpace, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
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
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void signUpButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signUpButtonActionPerformed
        logInButton.setBackground(new java.awt.Color(204, 204, 204));
        logInButton.setForeground(new java.awt.Color(102, 102, 102));
        signUpButton.setForeground(new java.awt.Color(0, 0, 0));
        signUpButton.setBackground(new java.awt.Color(255, 255, 255));
        signUpButton.setText("Sign Up");
        this.panelSpaceLayout.show(logInPanelSpace, "sp");
    }//GEN-LAST:event_signUpButtonActionPerformed

    private void logInButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logInButtonActionPerformed
        signUpButton.setBackground(new java.awt.Color(204, 204, 204));
        signUpButton.setForeground(new java.awt.Color(102, 102, 102));
        logInButton.setForeground(new java.awt.Color(0, 0, 0));
        logInButton.setBackground(new java.awt.Color(255, 255, 255));
        signUpButton.setText("Sign Up ");
        this.panelSpaceLayout.show(logInPanelSpace, "lp");
    }//GEN-LAST:event_logInButtonActionPerformed

    public static void main(String args[]) {
        FlatIntelliJLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LogIn().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel buttonBg;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton logInButton;
    private javax.swing.JPanel logInPanelSpace;
    private javax.swing.JButton signUpButton;
    // End of variables declaration//GEN-END:variables
}
