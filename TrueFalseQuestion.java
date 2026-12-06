/**
 * True/false question. Extends MultipleChoiceQuestion with only 2 options.
 *
 * Creator: Dinda Shalfa (98731)
 * Tester:  Pauland Ipa Philip (97768), Charleston Campbell (97313)
 */
public class TrueFalseQuestion extends MultipleChoiceQuestion {

    // easier to guess, so fewer points
    private static final int TF_POINTS = 5;

    public TrueFalseQuestion(String text, boolean answerIsTrue) {
        super(text, new String[] {"True", "False"}, answerIsTrue ? 0 : 1, TF_POINTS);
    }

    @Override
    public String getTypeLabel() {
        return "True or False";
    }
}
