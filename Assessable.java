/**
 * Interface for the quiz. QuizModule implements this.
 *
 * Creator: Dinda Shalfa (98731)
 * Tester:  Pauland Ipa Philip (97768), Charleston Campbell (97313)
 */
public interface Assessable {

    int getQuestionCount();

    int getCurrentIndex();

    Question getCurrentQuestion();

    // checks the answer, true if correct
    boolean submitAnswer(String answer);

    boolean hasNextQuestion();

    void nextQuestion();

    int getCorrectCount();

    int getPointsEarned();

    // score in percent (0 - 100)
    int getScorePercent();

    // message based on the score
    String getResultMessage();

    void restart();
}
