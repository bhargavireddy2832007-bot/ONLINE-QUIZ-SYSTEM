import java.util.Scanner;

public class Quiz {

    private Question[] questions;

    public Quiz() {

        questions = new Question[] {

            new Question(
                    "What is the capital of India?",
                    "Mumbai",
                    "New Delhi",
                    "Chennai",
                    "Kolkata",
                    'B'
            ),

            new Question(
                    "Which language is used for Android Development?",
                    "Python",
                    "Java",
                    "C",
                    "HTML",
                    'B'
            ),

            new Question(
                    "What does CPU stand for?",
                    "Central Processing Unit",
                    "Computer Processing Unit",
                    "Control Processing Unit",
                    "Central Program Unit",
                    'A'
            ),

            new Question(
                    "Which company developed Java?",
                    "Google",
                    "Microsoft",
                    "Sun Microsystems",
                    "Apple",
                    'C'
            ),

            new Question(
                    "How many bits are there in a byte?",
                    "4",
                    "8",
                    "16",
                    "32",
                    'B'
            )
        };
    }

    public void startQuiz() {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("================================");
        System.out.println(" ONLINE QUIZ APPLICATION ");
        System.out.println("================================");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));

            questions[i].displayQuestion();

            System.out.print("Enter Answer (A/B/C/D): ");

            char answer =
                    Character.toUpperCase(sc.next().charAt(0));

            if (answer == questions[i].correctAnswer) {

                System.out.println("Correct!");
                score++;

            } else {

                System.out.println("Wrong!");
                System.out.println(
                        "Correct Answer: "
                                + questions[i].correctAnswer);
            }
        }

        System.out.println("\n================================");
        System.out.println(" RESULT ");
        System.out.println("================================");

        System.out.println("Score: "
                + score + "/" + questions.length);

        double percentage =
                (score * 100.0) / questions.length;

        System.out.println(
                "Percentage: "
                        + percentage + "%");

        if (percentage >= 80) {

            System.out.println("Grade: A");

        } else if (percentage >= 60) {

            System.out.println("Grade: B");

        } else if (percentage >= 40) {

            System.out.println("Grade: C");

        } else {

            System.out.println("Grade: Fail");
        }

        sc.close();
    }
}
