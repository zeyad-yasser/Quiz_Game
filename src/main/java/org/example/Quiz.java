package org.example;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Quiz {
    private List<Question> questions;
    private static final Logger logger = LoggerFactory.getLogger(Quiz.class); // or Main.class, etc.

    public Quiz() {
        questions = new ArrayList<>();

        questions.add(new Question("What is the capital of France?",
                List.of(
                        new Answer('a', "Berlin"),
                        new Answer('b', "Madrid"),
                        new Answer('c', "Paris"),
                        new Answer('d', "Rome")
                ), 'c'));

        questions.add(new Question("Which planet is known as the Red Planet?",
                List.of(
                        new Answer('a', "Earth"),
                        new Answer('b', "Mars"),
                        new Answer('c', "Venus"),
                        new Answer('d', "Jupiter")
                ), 'b'));

        questions.add(new Question("Which language runs on the JVM?",
                List.of(
                        new Answer('a', "Python"),
                        new Answer('b', "C++"),
                        new Answer('c', "Java"),
                        new Answer('d', "Go")
                ), 'c'));

        questions.add(new Question("Who wrote 'Hamlet'?",
                List.of(
                        new Answer('a', "Tolstoy"),
                        new Answer('b', "Dickens"),
                        new Answer('c', "Homer"),
                        new Answer('d', "Shakespeare")
                ), 'd'));

        questions.add(new Question("Which number is a prime?",
                List.of(
                        new Answer('a', "4"),
                        new Answer('b', "6"),
                        new Answer('c', "7"),
                        new Answer('d', "9")
                ), 'c'));
    }
    public void startQuiz(User user, Scanner sc) {
        Collections.shuffle(questions);

        logger.info("Starting quiz for user: {}", user.getUserName());
        logger.info("Total questions: {}", questions.size());

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            logger.debug("Question {}: {}", i + 1, q.getQuestionText());

            System.out.println("\nQuestion " + (i + 1) + " of " + questions.size() + ":");
            System.out.println(q);

            char answer;
            while (true) {
                System.out.print("Please enter your answer (a/b/c/d): ");
                String input = sc.nextLine().trim().toLowerCase();
                if (input.length() == 1 && "abcd".indexOf(input.charAt(0)) != -1) {
                    answer = input.charAt(0);
                    break;
                } else {
                    System.out.println("Invalid input. Please enter one of a, b, c, or d.");
                    logger.warn("Invalid input received: {}", input);
                }
            }

            if (answer == q.getCorrectOption()) {
                System.out.println("Correct!");
                logger.info("User answered correctly.");
                user.increaseUserRecord();
            } else {
                System.out.println("Incorrect. The correct answer was: " + q.getCorrectOption());
                logger.info("User answered incorrectly. Correct was: {}", q.getCorrectOption());
            }

            System.out.println("**** Your Current Score is " + user.getUserRecord() + " / " + questions.size() + " ****");
            logger.debug("Current score: {} / {}", user.getUserRecord(), questions.size());
        }

        System.out.println("\nQuiz Complete! Your Final Score: " + user.getUserRecord() + " / " + questions.size());
        logger.info("Quiz complete for {}. Final Score: {} / {}", user.getUserName(), user.getUserRecord(), questions.size());
    }


}
