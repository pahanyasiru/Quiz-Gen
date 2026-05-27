package lk.geniusgen.quizgen.entity;

import java.util.Vector;

public class Quiz {
    
    private String quizTitle;
    private Vector<Question> questions;
    private int visibility;
    private int timeLimit;
    private String subject;
    private boolean randomizeQuestions;
    
    public void addQuestion(Question q){
        if(questions == null){
            questions = new Vector<>();
        }
        questions.add(q);
    }

    public Vector<Question> getQuestions() {
        return questions;
    }
    
    
    public void setQuizTitle(String quizTitle) {
        this.quizTitle = quizTitle;
    }

    public String getQuizTitle() {
        return quizTitle;
    }

    public void setTimeLimit(int timeLimit) {
        this.timeLimit = timeLimit;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setVisibility(int visibility) {
        this.visibility = visibility;
    }

    public int getVisibility() {
        return visibility;
    }

    public boolean isRandomizeQuestions() {
        return randomizeQuestions;
    }

    public void setRandomizeQuestions(boolean randomizeQuestions) {
        this.randomizeQuestions = randomizeQuestions;
    }
    
}
