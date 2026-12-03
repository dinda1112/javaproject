import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages student gamification:
 * - Badge: based on single-quiz score percentage
 * - Rank: based on all-time average accuracy across saved attempts in scores.txt
 *
 * Creator: [Your Name]
 * Tester: [Teammate Name]
 */
public class StudentProgress implements Gamifiable {

    private static final String SCORE_FILE = "scores.txt";

    private final String name;
    private int bestPoints;     // highest single-quiz points
    private int latestPoints;   // points earned on the most recent attempt

    public StudentProgress(String name) {
        this.name = name;
        this.bestPoints = loadHighestPoints(name);
        this.latestPoints = 0;
    }

    public String getName() {
        return name;
    }

    // ---------- Gamifiable (Points with Method Overloading) ----------

    @Override
    public void addPoints(int points) {
        this.latestPoints = Math.max(0, points);
        if (this.latestPoints > this.bestPoints) {
            this.bestPoints = this.latestPoints;
        }
    }

    // Overloaded method: adds base points plus a bonus
    @Override
    public void addPoints(int points, int bonus) {
        int attemptTotal = Math.max(0, points) + Math.max(0, bonus);
        this.latestPoints = attemptTotal;
        if (attemptTotal > this.bestPoints) {
            this.bestPoints = attemptTotal;
        }
    }

    @Override
    public int getTotalPoints() {
        return bestPoints;
    }

    // ---------- Average Accuracy & Attempts Tracking ----------

    @Override
    public int getAttemptsCount() {
        int count = 0;
        for (ScoreRecord record : loadLeaderboard()) {
            if (record.getName().equalsIgnoreCase(name)) {
                count++;
            }
        }
        return count;
    }

    @Override
    public double getAverageScore() {
        int sum = 0;
        int count = 0;
        for (ScoreRecord record : loadLeaderboard()) {
            if (record.getName().equalsIgnoreCase(name)) {
                sum += record.getScorePercent();
                count++;
            }
        }
        return count == 0 ? 0.0 : (double) sum / count;
    }

    // ---------- Badges (Single Quiz) & Ranks (All-Time Average %) ----------

    @Override
    public String getBadge(int scorePercent) {
        if (scorePercent >= 90) return "Gold (***)";
        if (scorePercent >= 75) return "Silver (**)";
        if (scorePercent >= 60) return "Bronze (*)";
        if (scorePercent >= 40) return "Beginner";
        return "Keep Trying";
    }

    // Rank is determined by the user's overall average percentage across all quizzes
    @Override
    public String getRank() {
        double avg = getAverageScore();
        if (avg >= 85.0) return "Java Master";
        if (avg >= 70.0) return "Java Expert";
        if (avg >= 50.0) return "Java Coder";
        if (avg >= 25.0) return "Java Apprentice";
        return "Novice";
    }

    // ---------- Dynamic File Storage (Write & Read) ----------

    @Override
    public void saveScoreToFile(int scorePercent) {
        ScoreRecord record = new ScoreRecord(
                name, scorePercent, latestPoints, getBadge(scorePercent));
        try (PrintWriter out = new PrintWriter(new FileWriter(SCORE_FILE, true))) {
            out.println(record.toFileLine());
        } catch (IOException ex) {
            System.err.println("Could not save score: " + ex.getMessage());
        }
    }

    @Override
    public List<ScoreRecord> loadLeaderboard() {
        List<ScoreRecord> records = new ArrayList<>();
        File file = new File(SCORE_FILE);
        if (!file.exists()) {
            return records;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                ScoreRecord record = ScoreRecord.fromFileLine(line);
                if (record != null) {
                    records.add(record);
                }
            }
        } catch (IOException ex) {
            System.err.println("Could not read scores: " + ex.getMessage());
        }

        Collections.sort(records);
        return records;
    }

    private int loadHighestPoints(String userName) {
        int highest = 0;
        for (ScoreRecord record : loadLeaderboard()) {
            if (record.getName().equalsIgnoreCase(userName)
                    && record.getQuizPoints() > highest) {
                highest = record.getQuizPoints();
            }
        }
        return highest;
    }
}