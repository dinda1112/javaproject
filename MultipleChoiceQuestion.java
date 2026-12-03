/**
 * A question where the user picks one option from a list.
 *
 * Creator:
 * Tester:
 */
public class MultipleChoiceQuestion extends Question {

    private final String[] options;
    private final int correctIndex;

    public MultipleChoiceQuestion(String text, String[] options, int correctIndex) {
        super(text);
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public MultipleChoiceQuestion(String text, String[] options, int correctIndex, int points) {
        super(text, points);
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public String[] getOptions() {
        return options;
    }

    @Override
    public String getTypeLabel() {
        return "Multiple Choice";
    }

    // check by the option's text
    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        return options[correctIndex].equals(answer);
    }

    // overload: check by the position of the option that was picked
    public boolean checkAnswer(int optionIndex) {
        return optionIndex == correctIndex;
    }

    @Override
    public String getCorrectAnswer() {
        return options[correctIndex];
    }
}
