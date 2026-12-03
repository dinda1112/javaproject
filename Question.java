/**
 * Base class for every quiz question.
 * It is abstract because a "plain" question does not know how to check an
 * answer - each question type (multiple choice, true/false, fill in the blank)
 * decides that for itself by overriding checkAnswer().
 *
 * Creator:
 * Tester:
 */
public abstract class Question {

    private final String text;
    private final int points;

    // most questions are worth 10 points
    protected Question(String text) {
        this(text, 10);
    }

    // overloaded constructor for questions worth a different amount
    protected Question(String text, int points) {
        this.text = text;
        this.points = points;
    }

    public String getText() {
        return text;
    }

    public int getPoints() {
        return points;
    }

    // short label shown above the question on the quiz screen
    public String getTypeLabel() {
        return "Question";
    }

    // true if the user's answer is correct
    public abstract boolean checkAnswer(String answer);

    // the correct answer as text, shown to the user after a wrong answer
    public abstract String getCorrectAnswer();
}
