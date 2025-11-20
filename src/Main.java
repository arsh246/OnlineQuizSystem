import quiz.models.Questions;
import quiz.service.QuizService;

public class Main {
    public static void main(String[] args) {

        Questions[] questions = new Questions[] {
                new Questions("What is the size of an int data type in Java??",
                        new String[] {"8 bit", "16 bit", "32 bit", "64 bit"}, "32 bit"),

                new Questions("Which method is the entry point of a Java program?",
                        new String[] {"start()", "main()", "run()", "init()"}, "main()"),

                new Questions("Which of these is NOT a valid access modifier in Java?",
                        new String[] {"public", "private", "protected", "package"}, "package"),
        };

        QuizService quizService = new QuizService(questions);
        quizService.start();
        quizService.showResult();
    }
}