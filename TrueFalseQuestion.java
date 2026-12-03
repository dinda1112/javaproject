/**
 * A true/false question is just a multiple choice question that always has
 * the same two options, so it extends MultipleChoiceQuestion instead of
 * repeating the same code.
 *
 * Creator:
 * Tester:
 */
public class TrueFalseQuestion extends MultipleChoiceQuestion {

    // true/false is easier to guess, so it is worth fewer points
    private static final int TF_POINTS = 5;

    public TrueFalseQuestion(String text, boolean answerIsTrue) {
        super(text, new String[] {"True", "False"}, answerIsTrue ? 0 : 1, TF_POINTS);
    }

    @Override
    public String getTypeLabel() {
        return "True or False";
    }
}
