package org.example;

public class Quiz  {
   private Question[]  questions = new Question[5];;

    public Quiz() {
       // questions = new Question[5];
        questions[0] = new Question("What is the capital of France?", "a) Berlin\nb) Madrid\nc) Paris\nd) Rome", 'c');
        questions[1] = new Question("Which planet is known as the Red Planet?", "a) Earth\nb) Mars\nc) Venus\nd) Jupiter", 'b');
        questions[2] = new Question("Which language runs on the JVM?", "a) Python\nb) C++\nc) Java\nd) Go", 'c');
        questions[3] = new Question("Who wrote 'Hamlet'?", "a) Tolstoy\nb) Dickens\nc) Homer\nd) Shakespeare", 'd');
        questions[4] = new Question("Which number is a prime?", "a) 4\nb) 6\nc) 7\nd) 9", 'c');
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
