public class Main {
    public static void main(String[] args) {

        QuizService quiz = new QuizService();

        quiz.addQuestion(new Question(
                "What is Java?",
                new String[]{"Language", "OS", "Database", "Browser"},
                1
        ));

        quiz.addQuestion(new Question(
                "Which uses FIFO?",
                new String[]{"Stack", "Queue", "Tree", "Graph"},
                2
        ));

        quiz.addQuestion(new Question(
                "Which is OOP concept?",
                new String[]{"Loop", "Encapsulation", "Variable", "Array"},
                2
        ));

        quiz.startQuiz();
    }
}