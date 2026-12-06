/**
 * Question where the user picks one option.
 *
 * Creator: Dinda Shalfa (98731)
 * Tester:  Pauland Ipa Philip (97768), Charleston Campbell (97313)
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

    // check using the option text
    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        return options[correctIndex].equals(answer);
    }

    // overloading: check using the option number
    public boolean checkAnswer(int optionIndex) {
        return optionIndex == correctIndex;
    }

    @Override
    public String getCorrectAnswer() {
        return options[correctIndex];
    }
}
