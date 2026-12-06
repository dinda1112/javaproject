/**
 * Question where the user types the answer.
 * Capital letters and extra spaces are ignored.
 *
 * Creator: Dinda Shalfa (98731)
 * Tester:  Pauland Ipa Philip (97768), Charleston Campbell (97313)
 */
public class FillBlankQuestion extends Question {

    // harder than picking, so more points
    private static final int FILL_POINTS = 15;

    private final String[] acceptedAnswers;

    public FillBlankQuestion(String text, String... acceptedAnswers) {
        super(text, FILL_POINTS);
        this.acceptedAnswers = acceptedAnswers;
    }

    @Override
    public String getTypeLabel() {
        return "Fill in the Blank";
    }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        String typed = answer.trim();
        for (String accepted : acceptedAnswers) {
            if (accepted.equalsIgnoreCase(typed)) return true;
        }
        return false;
    }

    // show the first answer
    @Override
    public String getCorrectAnswer() {
        return acceptedAnswers[0];
    }
}
