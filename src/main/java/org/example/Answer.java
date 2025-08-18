package org.example;


public class Answer {
    private char option;
    private String text;

    public Answer(char option, String text) {
        this.option = option;
        this.text = text;
    }

    public char getOption() {
        return option;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return option + ") " + text;
    }
}
