package lk.geniusgen.quizgen.gui;

import com.formdev.flatlaf.FlatIntelliJLaf;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;
import java.sql.ResultSet;
import static lk.geniusgen.quizgen.util.AppIconUtil.applyIcon;
import lk.geniusgen.quizgen.util.UserSession;
import lk.geniusgen.quizgen.connection.OfflineConnection;

public class SplashScreen extends javax.swing.JFrame {

    public static boolean alreadyLogged = false;

    public SplashScreen() {
        initComponents();
        init();
        checkConfig();
        loadingAnimation();
    }

    private void init() {
        applyIcon(this);
    }

    private void loadingAnimation() {
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i <= 100; i++) {
                    jProgressBar4.setValue(i);
                    if (i < 10) {
                        jLabel20.setText("Starting Application...");
                    } else if (i < 20) {
                        jLabel20.setText("Loading Core Modules...");
                    } else if (i < 30) {
                        jLabel20.setText("Initializing Databases...");
                    } else if (i < 40) {
                        jLabel20.setText("Loading User Profiles...");
                    } else if (i < 50) {
                        jLabel20.setText("Fetching Question Bank...");
                    } else if (i < 60) {
                        jLabel20.setText("Loading Quiz Papers...");
                    } else if (i < 70) {
                        jLabel20.setText("Setting Up Quiz Environment...");
                    } else if (i < 80) {
                        jLabel20.setText("Loading Timer & Score System...");
                    } else if (i < 90) {
                        jLabel20.setText("Finalizing Interface Components...");
                    } else if (i <= 100) {
                        jLabel20.setText("Almost Ready... Launching Quiz App!");
                    }

                    try {
                        Thread.sleep(120);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                if (alreadyLogged == true) {
                    Home home = new Home();
                    home.setVisible(true);
                    SplashScreen.this.dispose();
                } else {
                    LogIn logIn = new LogIn();
                    logIn.setVisible(true);
                    SplashScreen.this.dispose();
                }

            }
        });
        t.start();
    }

    private void checkConfig() {
        File configFile = new File("config/app.properties");

        if (configFile.exists()) {
            try {
                FileInputStream configFileData = new FileInputStream(configFile);
                Properties dataPairs = new Properties();

                dataPairs.load(configFileData);

                String rememberMe = dataPairs.getProperty("app.stayLoggedIn");
                String email = dataPairs.getProperty("app.email");
                String password = dataPairs.getProperty("app.password");
                String name = dataPairs.getProperty("app.name");

                if (rememberMe.equals("true") && email != null && password != null && name != null) {
                    String query = "SELECT * FROM `offline_user` WHERE `email`='" + email + "' AND"
                            + " `password` ='" + password + "'";
                    ResultSet r = OfflineConnection.executeSearch(query);
                    if (r.next()) {
                        UserSession.setUserId(r.getInt("id"));
                        System.out.println("he's registered");
                        alreadyLogged = true;
                    } else {
                        alreadyLogged = false;
                    }
                } else {
                    alreadyLogged = false;
                }

            } catch (Exception e) {
                System.out.println("Error loading config:");
                e.printStackTrace();
            }
        } else {
            System.out.println("Config file not found.");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLayeredPane4 = new javax.swing.JLayeredPane();
        jLabel16 = new javax.swing.JLabel();
        jProgressBar4 = new javax.swing.JProgressBar();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jLayeredPane4.setBackground(new java.awt.Color(255, 255, 255));
        jLayeredPane4.setOpaque(true);

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/geniusgen/quizgen/img/splashScreenMan.png"))); // NOI18N

        jProgressBar4.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jProgressBar4.setForeground(new java.awt.Color(102, 51, 0));
        jProgressBar4.setValue(50);
        jProgressBar4.setOpaque(true);
        jProgressBar4.setStringPainted(true);

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/geniusgen/quizgen/img/quizGenTextBrown.png"))); // NOI18N

        jLabel18.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 2, 24)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(51, 0, 0));
        jLabel18.setText("Genius Gen  Presents,");

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/geniusgen/quizgen/img/clipboard.png"))); // NOI18N

        jLabel20.setFont(new java.awt.Font("Shaimus Clean", 0, 12)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        jLabel1.setFont(new java.awt.Font("Shaimus Clean", 0, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("All Your Quizzes at One Place");

        jLayeredPane4.setLayer(jLabel16, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane4.setLayer(jProgressBar4, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane4.setLayer(jLabel17, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane4.setLayer(jLabel18, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane4.setLayer(jLabel19, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane4.setLayer(jLabel20, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane4.setLayer(jLabel1, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout jLayeredPane4Layout = new javax.swing.GroupLayout(jLayeredPane4);
        jLayeredPane4.setLayout(jLayeredPane4Layout);
        jLayeredPane4Layout.setHorizontalGroup(
            jLayeredPane4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jProgressBar4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jLayeredPane4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jLayeredPane4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jLayeredPane4Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jLayeredPane4Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)))
                .addGroup(jLayeredPane4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jLayeredPane4Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(jLayeredPane4Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jLayeredPane4Layout.setVerticalGroup(
            jLayeredPane4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jLayeredPane4Layout.createSequentialGroup()
                .addGroup(jLayeredPane4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jLayeredPane4Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jLayeredPane4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jLayeredPane4Layout.createSequentialGroup()
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel1)
                                .addGap(31, 31, 31)
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(jLayeredPane4Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)))
                .addComponent(jProgressBar4, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLayeredPane4)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLayeredPane4)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        FlatIntelliJLaf.setup();

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                SplashScreen splashScreen = new SplashScreen();
                splashScreen.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLayeredPane jLayeredPane4;
    private javax.swing.JProgressBar jProgressBar4;
    // End of variables declaration//GEN-END:variables
}
