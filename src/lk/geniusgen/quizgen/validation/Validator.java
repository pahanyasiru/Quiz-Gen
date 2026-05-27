package lk.geniusgen.quizgen.validation;

import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;
import lk.geniusgen.quizgen.connection.OfflineConnection;
import lk.geniusgen.quizgen.entity.SecurityQuestions;

public class Validator {

    public static boolean isNameValid(String name) {

        if (name.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please enter your name to proceed", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public static boolean isEmailValid(String email) {

        if (email.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please enter your email to proceed", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (!email.matches(Validation.EMAIL.validate())) {
            JOptionPane.showMessageDialog(null, "Please enter a valid email address", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        try {
            ResultSet rs = OfflineConnection.executeSearch("SELECT * FROM `offline_user` WHERE `email` = '" + email + "'");
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "This email is already registered on this device", 
                        "Alert", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        
        return true;
    }

    public static boolean isPasswordValid(String password) {
        if (password.isBlank()) {
            JOptionPane.showMessageDialog(null, "Password feild can not be empty", "Alert", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    
    public static boolean isSecurityAnswerValid(String answer) {
        if (answer.isBlank()) {
            JOptionPane.showMessageDialog(null, "Answer feild can not be empty", "Alert", JOptionPane.WARNING_MESSAGE);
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
