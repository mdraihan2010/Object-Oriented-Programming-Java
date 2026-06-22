package edu.university.exam;

import java.util.Scanner;
interface Evaluator {
    double evaluateScore();
}

interface Penalty {
    double applyPenalty(double score);
}

class Exam {
    String examId;
    String subjectName;

    Exam(String examId, String subjectName) {
        this.examId = examId;
        this.subjectName = subjectName;
    }

    double calculateScore(int correctAnswers) {
        return correctAnswers * 1.0;
    }

    double calculateScore(int correctAnswers, int wrongAnswers) {
        return correctAnswers * 1.0;
    }
}

class MCQExam extends Exam implements Evaluator, Penalty {

    int correctAnswers;
    int wrongAnswers;

    MCQExam(String examId, String subjectName, int correctAnswers, int wrongAnswers) {
        super(examId, subjectName);
        this.correctAnswers = correctAnswers;
        this.wrongAnswers = wrongAnswers;
    }

    @Override
    double calculateScore(int correctAnswers, int wrongAnswers) {
        double score = super.calculateScore(correctAnswers, wrongAnswers);
        return applyPenalty(score);
    }

    @Override
    public double applyPenalty(double score) {
        return score - (wrongAnswers * 0.5);
    }

    @Override
    public double evaluateScore() {
        return calculateScore(correctAnswers, wrongAnswers);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String examId = sc.nextLine();
        String subject = sc.nextLine();
        int correct = sc.nextInt();
        int wrong = sc.nextInt();

        Exam exam = new MCQExam(examId, subject, correct, wrong);

        System.out.println("Exam ID: " + exam.examId);
        System.out.println("Subject: " + exam.subjectName);

        MCQExam mcq = (MCQExam) exam;
        System.out.println("Final Score: " + mcq.evaluateScore());

        sc.close();
    }
}
