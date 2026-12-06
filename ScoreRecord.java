/**
 * One quiz attempt (one line in scores.txt).
 * Comparable is used to sort the leaderboard.
 *
 * Creator: Charleston Campbell (97313)
 * Tester:  Dinda Shalfa (98731), Pauland Ipa Philip (97768)
 */
public class ScoreRecord implements Comparable<ScoreRecord> {

    private final String name;
    private final int scorePercent;
    private final int quizPoints;
    private final String badge;

    public ScoreRecord(String name, int scorePercent, int quizPoints, String badge) {
        this.name = name;
        this.scorePercent = scorePercent;
        this.quizPoints = quizPoints;
        this.badge = badge;
    }

    public String getName() {
        return name;
    }

    public int getScorePercent() {
        return scorePercent;
    }

    public int getQuizPoints() {
        return quizPoints;
    }

    public String getBadge() {
        return badge;
    }

    // turn into a line for scores.txt
    public String toFileLine() {
        return name + "," + scorePercent + "," + quizPoints + "," + badge;
    }

    // read a line from scores.txt
    public static ScoreRecord fromFileLine(String line) {
        if (line == null || line.trim().isEmpty()) return null;
        String[] parts = line.split(",");
        if (parts.length < 4) return null;
        try {
            String name = parts[0].trim();
            int score = Integer.parseInt(parts[1].trim());
            int points = Integer.parseInt(parts[2].trim());
            String badge = parts[3].trim();
            return new ScoreRecord(name, score, points, badge);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // highest score first, then highest points
    @Override
    public int compareTo(ScoreRecord other) {
        if (other.scorePercent != this.scorePercent) {
            return Integer.compare(other.scorePercent, this.scorePercent);
        }
        return Integer.compare(other.quizPoints, this.quizPoints);
    }

    @Override
    public String toString() {
        String shortName = name.length() > 8 ? name.substring(0, 8) : name;
        return String.format("%-8s %3d%% %4dpts %s",
                shortName, scorePercent, quizPoints, badge);
    }
}