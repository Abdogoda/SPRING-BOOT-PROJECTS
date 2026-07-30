package com.games;

import java.util.*;

public class QuizGameProgram {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int questionsCount = 15;

//        INITIALIZE THE PROGRAM
        System.out.println("=".repeat(40));
        System.out.println("\t\t\tQUIZ GAME\t\t\t");
        System.out.println("=".repeat(40));
        System.out.println("Total Number of questions available: " + questionsCount);

//        GET RANDOM QUESTIONS
        System.out.print("How many questions do you want to answer (1-" + questionsCount + ") ? ");
        int numQuestions = scanner.nextInt();

        ArrayList<Question> selectedQuestions = randomQuestions(numQuestions);
        int size = selectedQuestions.size();

//        START THE QUIZ
        int score = 0;
        System.out.println("\nStarting quiz! Answer " + size + " questions.\n");

        for (int i = 0; i < size; i++) {
            System.out.println("=".repeat(40));
            System.out.println("Question (" + (i+1) + "/" + size + ")");

            Question question = selectedQuestions.get(i);
            question.display();

            System.out.print("Your answer number is: ");
            int userAnswer = scanner.nextInt();

            while (userAnswer < 1 || userAnswer > 5){
                System.out.print("Wrong choice, try again (1-4): ");
                userAnswer = scanner.nextInt();
            }

            if(question.isCorrect(userAnswer-1)){
                System.out.println("✅ CORRECT!");
                score++;
            }else{
                System.out.println(userAnswer);
                System.out.println("❌ WRONG! The correct answer is: " + question.getCorrectAnswer());
            }
            System.out.println("\n" + "-".repeat(30) + "\n");
        }

//        Display final score
        System.out.println("=".repeat(40));
        System.out.println("Your score: " + score + "/" + size);

        double percentage = (double) score / size * 100;
        System.out.printf("Percentage: %.1f%%\n", percentage);

        if(percentage >= 90) System.out.println("Grade: A+ Excellent!");
        else if(percentage >= 80) System.out.println("Grade: A Great Job!");
        else if(percentage >= 70) System.out.println("Grade: B Good!");
        else if(percentage >= 60) System.out.println("Grade: C Not bad!");
        else System.out.println("Grade: F Keep Trying!");

        scanner.close();
    }

    static ArrayList<Question> randomQuestions(int numQuestions){
        ArrayList<Question> questionBank = new ArrayList<>();

        questionBank.add(new Question("What is the capital of France?", new String[]{"Paris", "London", "Berlin", "Madrid"}, 0));
        questionBank.add(new Question("Which planet is known as the Red Planet?", new String[]{"Mars", "Jupiter", "Saturn", "Venus"}, 0));
        questionBank.add(new Question("How many continents are there?", new String[]{"5", "6", "7", "8"}, 1));
        questionBank.add(new Question("Who wrote 'Romeo and Juliet'?", new String[]{"Shakespeare", "Dickens", "Austen", "Twain"}, 0));
        questionBank.add(new Question("What is 10 × 5?", new String[]{"15", "50", "5", "105"}, 1));
        questionBank.add(new Question("What color is grass?", new String[]{"Blue", "Green", "Red", "Yellow"}, 1));
        questionBank.add(new Question("Who painted the Mona Lisa?", new String[]{"Da Vinci", "Van Gogh", "Picasso", "Rembrandt"}, 0));
        questionBank.add(new Question("What is the largest ocean on Earth?", new String[]{"Atlantic", "Indian", "Arctic", "Pacific"}, 3));
        questionBank.add(new Question("Which animal is known as the 'King of the Jungle'?", new String[]{"Tiger", "Lion", "Elephant", "Giraffe"}, 1));
        questionBank.add(new Question("What is the square root of 64?", new String[]{"6", "7", "8", "9"}, 2));
        questionBank.add(new Question("Who discovered gravity?", new String[]{"Einstein", "Newton", "Galileo", "Tesla"}, 1));
        questionBank.add(new Question("What is the chemical symbol for Gold?", new String[]{"Go", "Gd", "Au", "Ag"}, 2));
        questionBank.add(new Question("Which country gave the world pizza?", new String[]{"France", "Italy", "Greece", "Spain"}, 1));
        questionBank.add(new Question("What is the fastest animal on land?", new String[]{"Lion", "Cheetah", "Leopard", "Horse"}, 1));
        questionBank.add(new Question("Who was the first person to walk on the moon?", new String[]{"Buzz Aldrin", "Neil Armstrong", "Michael Collins", "Yuri Gagarin"}, 1));

        ArrayList<Question> shuffledQuestions = new ArrayList<>(questionBank);
        Collections.shuffle(shuffledQuestions);

        if(numQuestions > questionBank.size()){
            numQuestions = questionBank.size();
            System.out.println("Only " + questionBank.size() + " questions are available. Using all of them.");
        }
        else if (numQuestions <= 0) {
            numQuestions = 1;
            System.out.println("Must be at least one question. Using one.");
        }

        return new ArrayList<>(
                shuffledQuestions.subList(0, numQuestions)
        );
    }

    static class Question{
        private final String questionText;
        private final String[] answers;
        private final int correctAnsIdx;

        public Question(String questionText, String[] answers, int correctAnsIdx){
            this.questionText = questionText;
            this.answers = answers;
            this.correctAnsIdx = correctAnsIdx;
        }

        public String getCorrectAnswer(){
            return answers[correctAnsIdx];
        }

        // Check if answer is correct
        public boolean isCorrect(int answerIndex) {
            return answerIndex == correctAnsIdx;
        }

        // Display the question
        public void display() {
            System.out.println(questionText);
            for (int i = 0; i < answers.length; i++) {
                System.out.println((i + 1) + ". " + answers[i]);
            }
        }
    }
}
