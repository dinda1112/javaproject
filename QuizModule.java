import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The 20 quiz questions and the score for one attempt.
 *
 * Creator: Dinda Shalfa (98731)
 * Tester:  Pauland Ipa Philip (97768), Charleston Campbell (97313)
 */
public class QuizModule implements Assessable {

    private final List<Question> questions = new ArrayList<>();

    private int currentIndex;
    private int correctCount;
    private int pointsEarned;

    public QuizModule() {
        // multiple choice - 10 points
        add(1, new MultipleChoiceQuestion(
                "Java source code is compiled into what before it runs on the JVM?",
                new String[] {"Machine code", "Bytecode", "HTML", "Assembly"}, 1));
        add(2, new MultipleChoiceQuestion(
                "Which data type is used to store whole numbers?",
                new String[] {"int", "double", "boolean", "String"}, 0));
        add(3, new MultipleChoiceQuestion(
                "What is the result of 10 % 3?",
                new String[] {"3", "0", "1", "3.33"}, 2));
        add(5, new MultipleChoiceQuestion(
                "Which loop always runs its body at least once?",
                new String[] {"for", "while", "do-while", "for-each"}, 2));
        add(6, new MultipleChoiceQuestion(
                "int[] scores = {80, 95, 70};\nWhat is the value of scores[1]?",
                new String[] {"80", "95", "70", "Error"}, 1));
        add(8, new MultipleChoiceQuestion(
                "Which keyword is used to create an object from a class?",
                new String[] {"class", "this", "new", "create"}, 2));
        add(9, new MultipleChoiceQuestion(
                "Which keyword does a class use to follow an interface?",
                new String[] {"extends", "implements", "imports", "interface"}, 1));
        add(10, new MultipleChoiceQuestion(
                "Which keyword lets a subclass inherit from a superclass?",
                new String[] {"implements", "super", "inherits", "extends"}, 3));
        add(7, new MultipleChoiceQuestion(
                "Two methods in the same class have the same name but different "
                        + "parameters. What is this called?",
                new String[] {"Overriding", "Overloading", "Inheritance", "Encapsulation"}, 1));
        add(12, new MultipleChoiceQuestion(
                "For encapsulation, fields are usually declared as...",
                new String[] {"public", "static", "private", "final"}, 2));

        // true / false - 5 points
        add(6, new TrueFalseQuestion(
                "In Java, the first element of an array is at index 1.", false));
        add(2, new TrueFalseQuestion(
                "A boolean variable can only hold true or false.", true));
        add(4, new TrueFalseQuestion(
                "A switch statement can only check two possible outcomes.", false));
        add(9, new TrueFalseQuestion(
                "In a basic interface, the methods have no body (no implementation).", true));
        add(11, new TrueFalseQuestion(
                "@Override is written above a method that a subclass redefines "
                        + "from its parent class.", true));

        // fill in the blank - 15 points
        add(1, new FillBlankQuestion(
                "Every Java program starts running from the ______ method.", "main"));
        add(3, new FillBlankQuestion(
                "The logical AND operator in Java is written as ______.", "&&"));
        add(8, new FillBlankQuestion(
                "A class is a ______ that describes what an object will have and do.",
                "blueprint", "template"));
        add(5, new FillBlankQuestion(
                "A ______ loop repeats as long as its condition stays true.", "while"));
        add(1, new FillBlankQuestion(
                "JVM stands for Java ______ Machine.", "Virtual"));

        restart();
    }

    // add a question with its lesson number
    private void add(int lessonNumber, Question q) {
        q.setLessonNumber(lessonNumber);
        questions.add(q);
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
        Question q = getCurrentQuestion();
        boolean correct = q.checkAnswer(answer);   // subclass version runs
        recordResult(q, correct);
        return correct;
    }

    // overloading: answer picked from options
    public boolean submitAnswer(int optionIndex) {
        Question q = getCurrentQuestion();
        boolean correct = false;
        if (q instanceof MultipleChoiceQuestion) {
            correct = ((MultipleChoiceQuestion) q).checkAnswer(optionIndex);
        }
        recordResult(q, correct);
        return correct;
    }

    private void recordResult(Question q, boolean correct) {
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
        if (hasNextQuestion()) currentIndex++;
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
        return correctCount * 100 / questions.size();
    }

    // from the project brief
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
    }
}
