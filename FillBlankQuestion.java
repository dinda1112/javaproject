/**
 * A question where the user types the missing word.
 * More than one answer can be accepted (e.g. "int" and "Integer" style cases),
 * and capital letters / extra spaces are ignored.
 *
 * Creator:
 * Tester:
 */
public class FillBlankQuestion extends Question {

    // typing the answer is harder than picking it, so it is worth more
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
        if (answer == null || acceptedAnswers == null || acceptedAnswers.length == 0) return false;
        String typed = answer.trim();
        for (String accepted : acceptedAnswers) {
            if (accepted != null && accepted.equalsIgnoreCase(typed)) return true;
        }
        return false;
    }

    // the first accepted answer is the "main" one we show
    @Override
    public String getCorrectAnswer() {
        if (acceptedAnswers == null || acceptedAnswers.length == 0) return "";
        return acceptedAnswers[0];
    }
}
