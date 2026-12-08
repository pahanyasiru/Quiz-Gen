package lk.geniusgen.quizgen;

import lk.geniusgen.quizgen.entity.Question;
import lk.geniusgen.quizgen.entity.Quiz;
import lk.geniusgen.quizgen.entity.QuizVisibility;
import lk.geniusgen.quizgen.gui.QuizPlayArea;
import lk.geniusgen.quizgen.validation.Validation;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class QuizGenTest {

    private Quiz quiz;

    @BeforeClass
    public static void setUpClass() {
    }

    @AfterClass
    public static void tearDownClass() {
    }

    @Before
    public void setUp() {
        quiz = new Quiz();
        quiz.setQuizTitle("Java Basics");
    }

    @After
    public void tearDown() {
        quiz = null;
    }

    @Test
    public void testScoreCalculation() {
        assertEquals(80, QuizPlayArea.calculateScorePercentage(4, 5));
        assertEquals(100, QuizPlayArea.calculateScorePercentage(5, 5));
        assertEquals(0, QuizPlayArea.calculateScorePercentage(0, 0));
    }

    @Test
    public void testValidEmailFormat() {
        assertTrue("user@example.com".matches(Validation.EMAIL.validate()));
    }

    @Test
    public void testInvalidAndEmptyEmailFormat() {
        assertFalse("".matches(Validation.EMAIL.validate()));
        assertFalse("invalid-email".matches(Validation.EMAIL.validate()));
    }

    @Test
    public void testQuizAndVisibilityEntity() {
        Question q = new Question();
        q.setQuestion("What is JVM?");
        quiz.addQuestion(q);

        assertEquals("Java Basics", quiz.getQuizTitle());
        assertEquals(1, quiz.getQuestions().size());
        assertEquals(1, QuizVisibility.returnVisibilityId("Public").getVisibilityId());
    }
}
