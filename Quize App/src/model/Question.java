package model;

import java.util.List;

public class Question {

    private long id;
    private String text;
    private List<String> options;
    private int correctAnswer;
    private String category;
    private String difficulty;

    public Question(long id, String text, List<String> options, int correctAnswer, String category, String difficulty) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.category = category;
        this.difficulty = difficulty;
    }

    public long getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public String getCategory() {
        return category;
    }

    public String getDifficulty() {
        return difficulty;
    }
}
