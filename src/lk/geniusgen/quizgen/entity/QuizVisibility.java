
package lk.geniusgen.quizgen.entity;

import java.util.Vector;

public enum QuizVisibility {
    
    ONLY_WITH_ME("Only with me" , 1),PUBLIC("Public" , 2);
    
    String visibility;
    int visibilityId;
    
    QuizVisibility(String visibility, int visibilityId){
        this.visibility = visibility;
        this.visibilityId = visibilityId;
    }

    public String getVisibility() {
        return visibility;
    }

    public int getVisibilityId() {
        return visibilityId;
    }
    
    public static QuizVisibility returnVisibilityId(String visibility){
        for(QuizVisibility option : QuizVisibility.values()){
            if(option.getVisibility().equals(visibility)){
                return option;
            }
        }
        return null;
    }
    
    public static Vector getQuizVisibilityOptions(){
        Vector v = new Vector();
        for(QuizVisibility option : QuizVisibility.values()){
            v.add(option.getVisibility());
        }
        return v;
    }
}
