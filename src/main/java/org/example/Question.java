package org.example;

import java.util.List;

public class Question {
    private String questionText;
    private List<Answer> answers;
    private char correctOption;

    public Question(String questionText, List<Answer> answers, char correctOption) {
        this.questionText = questionText;
        this.answers = answers;
        this.correctOption = correctOption;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public char getCorrectOption() {
        return correctOption;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(questionText + "\n");
        for (Answer answer : answers) {
            sb.append(answer.toString()).append("\n");
        }
        return sb.toString();
    }
}
