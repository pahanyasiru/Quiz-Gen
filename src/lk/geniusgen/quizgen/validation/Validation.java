
package lk.geniusgen.quizgen.validation;


public enum Validation {
    
    EMAIL(){
        @Override
        public String validate(){
            return "^[a-zA-Z0-9_!#$%&amp;'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";
        }
    };
    
    public String validate(){
        return"";
    }
}
