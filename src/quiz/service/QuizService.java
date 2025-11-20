package quiz.service;

import quiz.interfaces.Quiz;
import quiz.models.Questions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class QuizService implements Quiz {

    private Questions[] questions;
    private String[] userAnswers;
    private int userScore = 0;

    public QuizService(Questions[] questions) {
        this.questions = questions;
        this.userAnswers = new String[questions.length];
    }


    @Override
    public void start() {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Online Quiz:");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("Question " + (i + 1) + ":");
            System.out.println(questions[i].getQuestionText());

            String[] options = questions[i].getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println("Option " + (j + 1) + ":" + options[j]);
            }

            System.out.println("Enter your answer (1-"+options.length+"):");
            int answerIndex = Integer.parseInt(input.nextLine());

            try {
                if(answerIndex < 1 || answerIndex > options.length) {
                    System.out.println("Invalid answer entered. 0 marks awarded.");
                    userAnswers[i] = "";
                }
                else {
                    userAnswers[i] = options[answerIndex-1];
                }

            }
            catch (InputMismatchException e) {
                System.out.println("Invalid input entered. 0 marks awarded.");
                userAnswers[i] = "";

            }

        }
        input.close();


    }

    @Override
    public void submitAnswer(int questionIndex, String answer) {
        if(questionIndex < 0 || questionIndex>userAnswers.length) {
            System.out.println("Invalid question index.");
        }
        else {
            userAnswers[questionIndex] = answer;
        }

    }

    @Override
    public void showResult() {
        for(int i = 0; i < questions.length; i++) {
            if(questions[i].getCorrectAnswer().equalsIgnoreCase(userAnswers[i])) {
                userScore++;
            }
        }
        System.out.println("The total score is  " + userScore + " out of " + questions.length);
        System.out.println("Thanks for participating in the quiz");

    }
}
