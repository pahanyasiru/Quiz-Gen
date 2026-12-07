import javax.swing.*;
import java.awt.event.*;

public class NewClass {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Editable Label");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 150);
        frame.setLayout(null);

        JLabel label = new JLabel("Click to edit");
        label.setBounds(50, 50, 200, 25);

        JTextField textField = new JTextField();
        textField.setBounds(50, 50, 200, 25);
        textField.setVisible(false);

        // Switch to text field when label is clicked
        label.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                textField.setText(label.getText());
                label.setVisible(false);
                textField.setVisible(true);
                textField.requestFocus();
            }
        });

        // Switch back to label when Enter is pressed or focus lost
        textField.addActionListener(e -> {
            label.setText(textField.getText());
            textField.setVisible(false);
            label.setVisible(true);
        });

        textField.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                label.setText(textField.getText());
                textField.setVisible(false);
                label.setVisible(true);
            }
        });

        frame.add(label);
        frame.add(textField);

        frame.setVisible(true);
    }
}
