package lk.geniusgen.quizgen.util;

public class UserSession {

    private static int userId = 0;

    public static int getUserId() {
        return userId;
    }

    public static void setUserId(int id) {
        userId = id;
    }
}
