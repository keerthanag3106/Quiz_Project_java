import java.util.*;

class QuizService {
    private ArrayList<Question> questions = new ArrayList<>();

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public void startQuiz() {
        Scanner sc = new Scanner(System.in);
        int score = 0;

        for (Question q : questions) {
            q.displayQuestion();

            int userAnswer = 0;

            while (true) {
                try {
                    System.out.print("Enter answer (1-4): ");
                    userAnswer = sc.nextInt();

                    if (userAnswer < 1 || userAnswer > 4) {
                        throw new Exception("Invalid");
                    }
                    break;

                } catch (Exception e) {
                    System.out.println("Invalid input. Try again.");
                    sc.nextLine();
                }
            }

            if (userAnswer == q.getCorrectAnswer()) {
                score++;
            }

            System.out.println();
        }

        System.out.println("Final Score: " + score + "/" + questions.size());
    }
}