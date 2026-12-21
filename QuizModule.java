import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Holds the quiz questions for the "Take Quiz" screen and keeps track of the
 * user's progress through one attempt.
 * The questions follow the same topics as the lessons in LearningModule.
 * Implements Assessable so Main.java can run the quiz without knowing which
 * question types are inside.
 *
 * Creator:
 * Tester:
 */
public class QuizModule implements Assessable {

    private final List<Question> questions = new ArrayList<>();

    private int currentIndex;
    private int correctCount;
    private int pointsEarned;
    private boolean currentQuestionAnswered;

    public QuizModule() {
        // ---------- multiple choice (10 points each) ----------
        questions.add(new MultipleChoiceQuestion(
                "Java source code is compiled into what before it runs on the JVM?",
                new String[] {"Machine code", "Bytecode", "HTML", "Assembly"}, 1));
        questions.add(new MultipleChoiceQuestion(
                "Which data type is used to store whole numbers?",
                new String[] {"int", "double", "boolean", "String"}, 0));
        questions.add(new MultipleChoiceQuestion(
                "What is the result of 10 % 3?",
                new String[] {"3", "0", "1", "3.33"}, 2));
        questions.add(new MultipleChoiceQuestion(
                "Which loop always runs its body at least once?",
                new String[] {"for", "while", "do-while", "for-each"}, 2));
        questions.add(new MultipleChoiceQuestion(
                "int[] scores = {80, 95, 70};\nWhat is the value of scores[1]?",
                new String[] {"80", "95", "70", "Error"}, 1));
        questions.add(new MultipleChoiceQuestion(
                "Which keyword is used to create an object from a class?",
                new String[] {"class", "this", "new", "create"}, 2));
        questions.add(new MultipleChoiceQuestion(
                "Which keyword does a class use to follow an interface?",
                new String[] {"extends", "implements", "imports", "interface"}, 1));
        questions.add(new MultipleChoiceQuestion(
                "Which keyword lets a subclass inherit from a superclass?",
                new String[] {"implements", "super", "inherits", "extends"}, 3));
        questions.add(new MultipleChoiceQuestion(
                "Two methods in the same class have the same name but different "
                        + "parameters. What is this called?",
                new String[] {"Overriding", "Overloading", "Inheritance", "Encapsulation"}, 1));
        questions.add(new MultipleChoiceQuestion(
                "For encapsulation, fields are usually declared as...",
                new String[] {"public", "static", "private", "final"}, 2));

        // ---------- true / false (5 points each) ----------
        questions.add(new TrueFalseQuestion(
                "In Java, the first element of an array is at index 1.", false));
        questions.add(new TrueFalseQuestion(
                "A boolean variable can only hold true or false.", true));
        questions.add(new TrueFalseQuestion(
                "A switch statement can only check two possible outcomes.", false));
        questions.add(new TrueFalseQuestion(
                "In a basic interface, the methods have no body (no implementation).", true));
        questions.add(new TrueFalseQuestion(
                "@Override is written above a method that a subclass redefines "
                        + "from its parent class.", true));

        // ---------- fill in the blank (15 points each) ----------
        questions.add(new FillBlankQuestion(
                "Every Java program starts running from the ______ method.", "main"));
        questions.add(new FillBlankQuestion(
                "The logical AND operator in Java is written as ______.", "&&"));
        questions.add(new FillBlankQuestion(
                "A class is a ______ that describes what an object will have and do.",
                "blueprint", "template"));
        questions.add(new FillBlankQuestion(
                "A ______ loop repeats as long as its condition stays true.", "while"));
        questions.add(new FillBlankQuestion(
                "JVM stands for Java ______ Machine.", "Virtual"));

        restart();
    }

    @Override
    public int getQuestionCount() {
        return questions.size();
    }

    @Override
    public int getCurrentIndex() {
        return currentIndex;
    }

    @Override
    public Question getCurrentQuestion() {
        return questions.get(currentIndex);
    }

    @Override
    public boolean submitAnswer(String answer) {
        if (currentQuestionAnswered) return false;
        Question q = getCurrentQuestion();
        boolean correct = q.checkAnswer(answer);   // runs the subclass's version
        recordResult(q, correct);
        return correct;
    }

    // overload: used when the answer was picked from a list of options
    public boolean submitAnswer(int optionIndex) {
        if (currentQuestionAnswered) return false;
        Question q = getCurrentQuestion();
        boolean correct = false;
        if (q instanceof MultipleChoiceQuestion) {
            correct = ((MultipleChoiceQuestion) q).checkAnswer(optionIndex);
        }
        recordResult(q, correct);
        return correct;
    }

    private void recordResult(Question q, boolean correct) {
        currentQuestionAnswered = true;
        if (correct) {
            correctCount++;
            pointsEarned += q.getPoints();
        }
    }

    @Override
    public boolean hasNextQuestion() {
        return currentIndex < questions.size() - 1;
    }

    @Override
    public void nextQuestion() {
        if (hasNextQuestion()) {
            currentIndex++;
            currentQuestionAnswered = false;
        }
    }

    @Override
    public int getCorrectCount() {
        return correctCount;
    }

    @Override
    public int getPointsEarned() {
        return pointsEarned;
    }

    @Override
    public int getScorePercent() {
        if (questions.isEmpty()) return 0;
        return correctCount * 100 / questions.size();
    }

    // scale given in the project brief
    @Override
    public String getResultMessage() {
        int percent = getScorePercent();
        if (percent >= 80) return "Outstanding!";
        if (percent >= 60) return "That's good!";
        if (percent >= 40) return "Good try!";
        if (percent >= 20) return "You can do better!";
        return "Don't give up!";
    }

    @Override
    public void restart() {
        Collections.shuffle(questions);
        currentIndex = 0;
        correctCount = 0;
        pointsEarned = 0;
        currentQuestionAnswered = false;
    }
}
