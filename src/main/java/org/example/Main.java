package org.example;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;





public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        logger.info("Quiz Application started");

        String name;
        while (true) {
            System.out.print("Please enter your name: ");
            name = sc.nextLine().trim();
            if (!name.isEmpty()) break;
            logger.warn("Empty name entered");
            System.out.println("Name cannot be empty. Try again.");
        }

        User user = new User(name);
        Quiz quiz = new Quiz();
        quiz.startQuiz(user, sc); // ✅ Pass Scanner to Quiz

        logger.info("Quiz finished for user: {}", user.getUserName());
        System.out.println("Thanks for playing, " + user.getUserName() + "!");
        sc.close();
    }
}
