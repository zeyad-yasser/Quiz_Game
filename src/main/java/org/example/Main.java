package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User[]  users  = new User[2];
        Quiz quiz = new Quiz();
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Quiz Application!..");
        users[1] = new User();
        System.out.print("Please enter your name: ");
        users[1].setUserName(sc.nextLine());
        int noQuestions = quiz.getNoQuestions();
        int finalScore = 0;
        System.out.println("\nHello "+users[1].getUserName()+"!"+ " Starting your quiz...\nYou will answer 5 random questions.");
        for (int i = 0; i < noQuestions; i++)
        {
            System.out.println();
            System.out.println("Question " + (i+1) + " of "+ noQuestions + " : ");
            System.out.println(quiz.getQuestion()[i]);
            System.out.print("Please enter your Answer: ");
            char answer = sc.next().charAt(0);

            if(answer == quiz.getQuestion()[i].getCorrectAnswer())
            {
                System.out.println("Correct! ");
                users[1].increaseUserRecord();
            }
            else {
                System.out.println("Sorry, your answer is incorrect.");
                System.out.println("Try again.");
            }
            System.out.println("---------------------------------------\n **** Your Current Score is " + users[1].getUserRecord()+" / " +noQuestions+" ****");
           finalScore = users[1].getUserRecord();
        }
        System.out.println("---------------------------------------");
        System.out.println("Quiz Complete! \nYour Final Score: "+ finalScore +"/" + noQuestions);

        System.out.println("Thanks for playing, " + users[1].getUserName() +"!");
        sc.close();
    }
}