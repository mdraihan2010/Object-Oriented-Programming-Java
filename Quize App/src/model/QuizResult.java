package model;

import java.time.LocalDateTime;

public class QuizResult {

    private String name;
    private String email;
    private int score;
    private int total;
    private String category;
    private String difficulty;
    private int timeTaken;
    private LocalDateTime completedAt;

    public QuizResult(String name, String email, int score, int total, String category, String difficulty, int timeTaken) {

        this.name = name;
        this.email = email;
        this.score = score;
        this.total = total;
        this.category = category;
        this.difficulty = difficulty;
        this.timeTaken = timeTaken;
        this.completedAt = LocalDateTime.now();
    }

    public double getPercentage() {
        return (score * 100.0) / total;
    }

    public int getScore() {
        return score;
    }

    public String getName() {
        return name;
    }
}
