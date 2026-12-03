import java.util.List;
public interface Gamifiable {
    void addPoints(int points);
    void addPoints(int points, int bonus);   // method overloading
    int getTotalPoints();
    double getAverageScore();
    int getAttemptsCount();
    String getBadge(int scorePercent);
    String getRank();
    void saveScoreToFile(int scorePercent);
    List<ScoreRecord> loadLeaderboard();
}