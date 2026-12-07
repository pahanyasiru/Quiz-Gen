
package lk.geniusgen.quizgen.entity;

import java.util.Vector;

public class Question {
    
    private String Question;
    private int questionType;
    private Vector<String> options;
    private boolean trueOrFalse;
    private String correctAnswer;
    private int mcqCorrectAnswerId;
    private boolean onlyThisAnsCorrect;
    private int questionId;

    public void setQuestion(String Question) {
        this.Question = Question;
    }

    public String getQuestion() {
        return Question;
    }

    public void setQuestionType(int questionType) {
        this.questionType = questionType;
    }

    public int getQuestionType() {
        return questionType;
    }

    public void setOptions(Vector<String> options) {
        this.options = options;
    }

    public Vector<String> getOptions() {
        return options;
    }

    public void setTrueOrFalse(boolean trueOrFalse) {
        this.trueOrFalse = trueOrFalse;
    }

    public boolean isTrueOrFalse() {
        return trueOrFalse;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setOnlyThisAnsCorrect(boolean onlyThisAnsCorrect) {
        this.onlyThisAnsCorrect = onlyThisAnsCorrect;
    }
    
    public boolean isOnlyThisAnsCorrect() {
        return onlyThisAnsCorrect;
    }

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public void setMcqCorrectAnswerId(int mcqCorrectAnswerId) {
        this.mcqCorrectAnswerId = mcqCorrectAnswerId;
    }

    public int getMcqCorrectAnswerId() {
        return mcqCorrectAnswerId;
    }
}
