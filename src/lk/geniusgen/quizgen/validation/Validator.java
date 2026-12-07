package lk.geniusgen.quizgen.validation;

import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import lk.geniusgen.quizgen.connection.OfflineConnection;
import lk.geniusgen.quizgen.entity.SecurityQuestions;

public class Validator {

    public static boolean isNameValid(String name) {

        if (name.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please enter your name to proceed", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (name.length() > 45) {
            JOptionPane.showMessageDialog(null, "Name cannot exceed 45 characters", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public static boolean isEmailValid(String email) {

        if (email.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please enter your email to proceed", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (email.length() > 50) {
            JOptionPane.showMessageDialog(null, "Email cannot exceed 50 characters", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (!email.matches(Validation.EMAIL.validate())) {
            JOptionPane.showMessageDialog(null, "Please enter a valid email address", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        try (PreparedStatement ps = OfflineConnection.startConnection().prepareStatement("SELECT * FROM `offline_user` WHERE `email` = ?")) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "This email is already registered on this device",
                            "Alert", JOptionPane.WARNING_MESSAGE);
                    return false;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error while checking email: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }

    public static boolean isPasswordValid(String password) {
        if (password.isBlank()) {
            JOptionPane.showMessageDialog(null, "Password feild can not be empty", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (password.length() > 20) {
            JOptionPane.showMessageDialog(null, "Password cannot exceed 20 characters", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    
    public static boolean isSecurityAnswerValid(String answer) {
        if (answer.isBlank()) {
            JOptionPane.showMessageDialog(null, "Answer feild can not be empty", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (answer.length() > 45) {
            JOptionPane.showMessageDialog(null, "Answer cannot exceed 45 characters", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    
    public static boolean isSecurityQuestionValid(String selectedQuestion) {
    if (selectedQuestion == null || selectedQuestion.equals(SecurityQuestions.NOT_SELECTED.getQuestion())) {
        JOptionPane.showMessageDialog(null, "Please select a security question", "Alert", JOptionPane.WARNING_MESSAGE);
        return false;
    }
    return true;
}

}
