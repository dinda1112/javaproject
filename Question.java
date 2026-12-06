/**
 * Parent class of all question types.
 * Abstract because each type checks the answer in its own way.
 *
 * Creator: Dinda Shalfa (98731)
 * Tester:  Pauland Ipa Philip (97768), Charleston Campbell (97313)
 */
public abstract class Question {

    private final String text;
    private final int points;
    private int lessonNumber;   // 0 = no lesson

    // most questions are worth 10 points
    protected Question(String text) {
        this(text, 10);
    }

    // overloaded constructor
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

    public int getLessonNumber() {
        return lessonNumber;
    }

    public void setLessonNumber(int lessonNumber) {
        this.lessonNumber = lessonNumber;
    }

    // shown above the question
    public String getTypeLabel() {
        return "Question";
    }

    public abstract boolean checkAnswer(String answer);

    // shown after a wrong answer
    public abstract String getCorrectAnswer();
}
