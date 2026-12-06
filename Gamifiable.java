import java.util.List;

/**
 * Interface for points, badges, rank and saving scores.
 * StudentProgress implements this.
 *
 * Creator: Charleston Campbell (97313)
 * Tester:  Dinda Shalfa (98731), Pauland Ipa Philip (97768)
 */
public interface Gamifiable {
    void addPoints(int points);
    void addPoints(int points, int bonus);   // overloading
    int getTotalPoints();
    double getAverageScore();
    int getAttemptsCount();
    String getBadge(int scorePercent);
    String getRank();
    void saveScoreToFile(int scorePercent);
    List<ScoreRecord> loadLeaderboard();
}