package lk.geniusgen.quizgen.entity;

import java.util.Vector;

public enum SecurityQuestions {

    NOT_SELECTED("Select security question", 0),
    BORN_HOSPITAL_NAME("Name of the hospital you were born?", 1),
    FAVORITE_SONG("What is your favourite Song?", 2),
    PRE_BEST_FRIEND("Who was your pre school best friend?", 3),
    FAVORITE_SINGER("Who's your favourite singer?", 4),
    PRE_SCHOOL("Name of your first pre school?", 5);

    private String question;
    private int id = 0;

    SecurityQuestions(String question, int id) {
        this.question = question;
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public int getId() {
        return id;
    }
    
    public static Vector<String> getAllQuestions() {
        SecurityQuestions[] vals = values();
        Vector<String> v = new Vector<>();
        for (int i = 0; i < vals.length; i++) {
            v.add(vals[i].getQuestion());
        }
        return v;
    }

}
