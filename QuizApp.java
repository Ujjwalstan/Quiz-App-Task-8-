import java.util.*;

class Question {
    String prompt;
    List<String> options;
    int correctIndex;

    Question(String prompt, List<String> options, int correctIndex) {
        this.prompt = prompt;
        this.options = options;
        this.correctIndex = correctIndex;
    }
}

public class QuizApp {
    private List<Question> questions;
    private Scanner scanner;

    public QuizApp() {
        scanner = new Scanner(System.in);
        questions = new ArrayList<>();
        loadSampleQuestions();
    }

    // Sample questions (you can edit or replace these)
    private void loadSampleQuestions() {
        questions.add(new Question(
            "Which keyword is used to define a class in Java?",
            Arrays.asList("function", "class", "classify", "def"),
            1
        ));
        questions.add(new Question(
            "What does JVM stand for?",
            Arrays.asList("Java Visual Machine", "Java Virtual Machine", "Just Virtual Machine", "Java Value Manager"),
            1
        ));
        questions.add(new Question(
            "Which collection allows duplicate elements?",
            Arrays.asList("Set", "Map", "List", "None of these"),
            2
        ));
        questions.add(new Question(
            "Which loop is best when number of iterations is unknown?",
            Arrays.asList("for-loop", "while-loop", "do-while-loop", "enhanced for-loop"),
            1
        ));
        questions.add(new Question(
            "Which interface represents a mapping between keys and values?",
            Arrays.asList("List", "Set", "Map", "Queue"),
            2
        ));
    }

    private void start() {
        System.out.println("=== Welcome to the Online Quiz App ===");
        System.out.println("Rules: Enter the option number (e.g., 1, 2, 3, ...).");
        System.out.println("Type 'exit' anytime to quit.");
        System.out.println();

        Collections.shuffle(questions); // shuffle questions

        int score = 0;
        int qNo = 1;

        for (Question q : questions) {
            System.out.println("Q" + qNo + ": " + q.prompt);
            int i = 1;
            for (String opt : q.options) {
                System.out.println("  " + i + ". " + opt);
                i++;
            }

            Integer choice = readChoice(q.options.size());
            if (choice == null) {
                System.out.println("Quiz ended by user.");
                break;
            }

            if (choice - 1 == q.correctIndex) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong. Correct answer: " + (q.correctIndex + 1) + ". " + q.options.get(q.correctIndex) + "\n");
            }
            qNo++;
        }

        System.out.println("=== Quiz Finished ===");
        System.out.println("Your score: " + score + " out of " + questions.size());
        double percent = (100.0 * score) / questions.size();
        System.out.printf("Percentage: %.2f%%\n", percent);
    }

    // Read user choice, return null if user typed 'exit'
    private Integer readChoice(int maxOption) {
        while (true) {
            System.out.print("Your answer: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) {
                return null;
            }
            try {
                int val = Integer.parseInt(line);
                if (val >= 1 && val <= maxOption) return val;
            } catch (NumberFormatException e) {
                // ignore and reprompt
            }
            System.out.println("Invalid input. Enter a number between 1 and " + maxOption + " or 'exit'.");
        }
    }

    public static void main(String[] args) {
        QuizApp app = new QuizApp();
        app.start();
    }
}