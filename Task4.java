import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String username = "admin";
        String password = "1234";

        System.out.println("===== ONLINE EXAMINATION SYSTEM =====");

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!user.equals(username) || !pass.equals(password)) {
            System.out.println("Invalid Login Credentials!");
            return;
        }

        System.out.println("\nLogin Successful!");
        System.out.println("Exam Started...\n");

        String[] questions = {
                "1. Which language is platform independent?",
                "2. Which keyword is used for inheritance in Java?",
                "3. Which company developed Java?",
                "4. Which collection does not allow duplicate values?",
                "5. JVM stands for?"
        };

        String[][] options = {
                {"A. C", "B. C++", "C. Java", "D. Python"},
                {"A. extends", "B. implement", "C. inherit", "D. super"},
                {"A. Google", "B. Microsoft", "C. Sun Microsystems", "D. IBM"},
                {"A. List", "B. ArrayList", "C. Set", "D. Vector"},
                {"A. Java Variable Machine", "B. Java Virtual Machine", "C. Java Verified Machine", "D. Java Vendor Machine"}
        };

        char[] answers = {'C', 'A', 'C', 'C', 'B'};

        int score = 0;

        for (int i = 0; i < questions.length; i++) {

            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Your Answer: ");
            char userAnswer = Character.toUpperCase(sc.next().charAt(0));

            if (userAnswer == answers[i]) {
                score++;
            }

            System.out.println();
        }

        System.out.println("===== EXAM COMPLETED =====");
        System.out.println("Correct Answers: " + score);
        System.out.println("Total Questions: " + questions.length);

        double percentage = ((double) score / questions.length) * 100;

        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 60) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        sc.close();
    }
}
