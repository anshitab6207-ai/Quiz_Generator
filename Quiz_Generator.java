import java.util.Scanner;

public class Quiz_Generator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "What is the capital of India?",
                "Which language is used for Android Development?",
                "Who is known as the Father of Java?",
                "Which company developed Java?",
                "What does CPU stand for?"
        };

        String[][] options = {
                {"a) Mumbai", "b) Delhi", "c) Chennai", "d) Kolkata"},
                {"a) Python", "b) Java", "c) C", "d) HTML"},
                {"a) Dennis Ritchie", "b) James Gosling", "c) Bjarne Stroustrup", "d) Guido van Rossum"},
                {"a) Microsoft", "b) Google", "c) Sun Microsystems", "d) Apple"},
                {"a) Central Processing Unit", "b) Computer Processing Unit", "c) Central Program Utility", "d) Core Processing Unit"}
        };

        char[] answers = {'b', 'b', 'b', 'c', 'a'};

        int score = 0;

        System.out.println("===== QUIZ GENERATOR =====");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (a/b/c/d): ");
            char userAnswer = sc.next().toLowerCase().charAt(0);

            if (userAnswer == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong!");
                System.out.println("Correct Answer: " + answers[i]);
            }
        }

        System.out.println("\n===== QUIZ COMPLETED =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        double percentage = (score * 100.0) / questions.length;

        System.out.printf("Percentage: %.2f%%\n", percentage);

        if (percentage >= 80) {
            System.out.println("Grade: Excellent");
        } else if (percentage >= 60) {
            System.out.println("Grade: Good");
        } else {
            System.out.println("Grade: Needs Improvement");
        }

        sc.close();
    }
}