import java.util.HashMap;

public class User {
    private String name;
    private HashMap<String, Integer> scores;

    public User(String name) {
        this.name = name;
        scores = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public void setScore(String topic, int score) {
        scores.put(topic, score);
    }

    public int getScore(String topic) {
        return scores.getOrDefault(topic, 0);
    }

    public HashMap<String, Integer> getScores() {
        return scores;
    }
}
