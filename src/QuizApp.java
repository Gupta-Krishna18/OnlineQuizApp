import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Create questions
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("What is the size of int in Java?",
                Arrays.asList("1 byte", "2 bytes", "4 bytes", "8 bytes"), 2));
        questions.add(new Question("Which keyword is used to inherit a class in Java?",
                Arrays.asList("extends", "implements", "inherits", "super"), 0));
        questions.add(new Question("Which collection allows duplicates?",
                Arrays.asList("Set", "List", "Map", "Queue"), 1));
        questions.add(new Question("Which loop is known as enhanced for loop?",
                Arrays.asList("while", "do-while", "for-each", "switch"), 2));
        questions.add(new Question("Which method is used to start a thread?",
                Arrays.asList("start()", "run()", "execute()", "begin()"), 0));

        // Step 2: Shuffle the questions (optional)
        Collections.shuffle(questions);

        int score = 0;

        // Step 3: Ask questions
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ". " + q.getQuestionText());

            List<String> opts = q.getOptions();
            for (int j = 0; j < opts.size(); j++) {
                System.out.println((j + 1) + ". " + opts.get(j));
            }

            System.out.print("Your answer (1-4): ");
            int userAns = sc.nextInt();

            if (userAns - 1 == q.getCorrectAnswerIndex()) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + opts.get(q.getCorrectAnswerIndex()));
            }
        }

        // Step 4: Display result
        System.out.println("\n🎯 Quiz Completed!");
        System.out.println("You scored: " + score + " / " + questions.size());

        // Step 5: Grade
        if (score == questions.size()) {
            System.out.println("🏆 Excellent!");
        } else if (score >= 3) {
            System.out.println("👍 Good Job!");
        } else {
            System.out.println("📘 Keep Practicing!");
        }

        sc.close();
    }
}
