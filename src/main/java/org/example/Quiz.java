package org.example;

public class Quiz  {
   private Question[]  questions = new Question[5];;

    public Quiz() {
        //Question[] questions;
        questions[0] = new Question("QText_1", "QAnsws_1", 'A');
        questions[1] = new Question("QText_2", "QAnsws_2", 'B');
        questions[2] = new Question("QText_3", "QAnsws_3", 'C');
        questions[3] = new Question("QText_4", "QAnsws_4", 'D');
        questions[4] = new Question("QText_5", "QAnsws_5", 'E');
    }
    int getNoQuestions()
    {
        return questions.length;
    }
    public Question[] getQuestion()
    {
        return questions;
    }
}
