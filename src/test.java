import javax.swing.*;
import java.awt.*;

public class test {
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame();

        // Set it to be undecorated (no title bar, no borders)
        frame.setUndecorated(true);

        // Close operation
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Get the default screen device
        GraphicsDevice gd = GraphicsEnvironment
                .getLocalGraphicsEnvironment()
                .getDefaultScreenDevice();

        // Optional: Check if fullscreen is supported
        if (gd.isFullScreenSupported()) {
            // Go fullscreen
            gd.setFullScreenWindow(frame);
        } else {
            // Fallback (just maximize if fullscreen not supported)
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setVisible(true);
        }

        // Add your main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.BLACK); // just for visibility
        frame.add(mainPanel);
    }
}
