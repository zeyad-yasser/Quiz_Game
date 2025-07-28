package org.example;

public class Question {
    String questionText;
    String possibleAnswers;
    char correctAnswer;
    Question (String questionText, String possibleAnswers, char correctAnswer) {
            this.questionText = questionText;
            this.possibleAnswers = possibleAnswers;
            this.correctAnswer = correctAnswer;
        }
    Question(){}

    public String getQuestionText() {
        return this.questionText;
    }
    public String getQuestionAnswers() {
        return this.possibleAnswers;
    }
    public char getCorrectAnswer() {
        return this.correctAnswer;
    }
    @Override
    public String toString() {
        return questionText + "\n" + possibleAnswers;
    }

    }
