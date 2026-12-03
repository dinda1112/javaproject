/**
 * Contract for anything that tests the user with questions and gives a score.
 * QuizModule implements it. Another kind of test (e.g. a timed challenge)
 * could implement the same methods and reuse the same result screen.
 * This is a plain Java interface - it has nothing to do with the GUI.
 *
 * Creator:
 * Tester:
 */
public interface Assessable {

    // total number of questions in one attempt
    int getQuestionCount();

    // position of the current question, starting at 0
    int getCurrentIndex();

    Question getCurrentQuestion();

    // marks the answer for the current question, returns true if correct
    boolean submitAnswer(String answer);

    boolean hasNextQuestion();

    void nextQuestion();

    int getCorrectCount();

    // points earned in this attempt (questions are worth different points)
    int getPointsEarned();

    // score as a percentage from 0 to 100
    int getScorePercent();

    // motivational message based on the percentage
    String getResultMessage();

    // start again with the questions in a new order
    void restart();
}
