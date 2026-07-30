package com.games;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
import java.util.Timer;
import java.util.TimerTask;

public class QuizTimerFile {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String path = "src/com/games/question_bank.txt";

        System.out.println("*".repeat(50));
        System.out.println("WELCOME TO OUR QUIZ PROGRAM");
        System.out.println("*".repeat(50) + "\n");

        try {
            ArrayList<Question> questions = initializeQuizQuestions(path);
            int count = 0;

            if (!questions.isEmpty()) {
                int size = questions.size();
                do {
                    System.out.print("Enter the number of questions you want to answer between 1 - " + size + ": ");
                    count = scanner.nextInt();
                } while (count < 1 || count > size);

                ArrayList<Question> selectedQuestions = getRandomQuestions(questions, count);
                start(selectedQuestions);
            } else {
                System.out.println("No questions loaded. Please check the file.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }

        scanner.close();
    }

    static void start(ArrayList<Question> questions) {
        int size = questions.size();
        int totalTime = size * 10;
        boolean[] isTimeUp = {false};
        boolean[] quizCompleted = {false};

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                if (!quizCompleted[0]) {
                    isTimeUp[0] = true;
                    System.out.println("\n⏰ TIME'S UP!");
                    timer.cancel();
                    endQuiz(questions, true);
                }
            }
        };

        System.out.println("⏰ Quiz started! You have " + totalTime + " seconds for " + size + " questions");
        timer.schedule(task, totalTime * 1000L); // Run once after totalTime seconds

        // Run the quiz
        runQuiz(questions, isTimeUp, timer, quizCompleted);
    }

    static void runQuiz(ArrayList<Question> questions, boolean[] isTimeUp, Timer timer, boolean[] quizCompleted) {
        for (int i = 0; i < questions.size(); i++) {
            if (isTimeUp[0]) {
                System.out.println("\n⏰ Time is up! Quiz ended.");
                break;
            }

            System.out.println("\n" + "*".repeat(50));
            System.out.println("Question " + (i + 1) + " of " + questions.size());
            System.out.println("*".repeat(50));

            Question q = questions.get(i);
            q.display();

            int ans = -1;
            boolean validInput = false;
            while (!validInput && !isTimeUp[0]) {
                try {
                    System.out.print("Enter your answer (1-4): ");
                    ans = scanner.nextInt();
                    if (ans >= 1 && ans <= 4) {
                        validInput = true;
                        q.setSelectedAnswer(ans - 1);
                    } else {
                        System.out.println("Please enter a number between 1 and 4.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); // Clear invalid input
                }
            }
        }

        // Quiz completed successfully
        if (!isTimeUp[0]) {
            quizCompleted[0] = true;
            timer.cancel();
            System.out.println("\n✅ You completed the quiz!");
            endQuiz(questions, false);
        }
    }

    static void endQuiz(ArrayList<Question> questions, boolean timeUp) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📝 QUIZ RESULTS");
        System.out.println("=".repeat(50));

        int correctCount = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            boolean isCorrect = q.isCorrect();
            if (isCorrect) correctCount++;

            System.out.println("\nQ" + (i + 1) + ": " + q.questionText);
            System.out.println("  Your answer: " + (q.getSelectedAnswer() + 1) + ". " +
                    (q.getSelectedAnswer() >= 0 ? q.answers.get(q.getSelectedAnswer()) : "Not answered"));
            System.out.println("  Correct answer: " + (q.correctAnsIdx + 1) + ". " + q.getCorrectAnswer());
            System.out.println("  Result: " + (isCorrect ? "✅ Correct!" : "❌ Wrong"));
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("📊 FINAL SCORE: " + correctCount + "/" + questions.size());
        double percentage = (correctCount * 100.0) / questions.size();
        System.out.printf("Percentage: %.1f%%\n", percentage);

        // Grade
        if (percentage >= 90) {
            System.out.println("🏆 Grade: A - Excellent!");
        } else if (percentage >= 80) {
            System.out.println("🌟 Grade: B - Very Good!");
        } else if (percentage >= 70) {
            System.out.println("📚 Grade: C - Good!");
        } else if (percentage >= 60) {
            System.out.println("📖 Grade: D - Keep Practicing!");
        } else {
            System.out.println("💪 Grade: F - Review and Try Again!");
        }

        if (timeUp) {
            System.out.println("\n⏰ Note: Time ran out! Some answers may be incomplete.");
        }
        System.out.println("=".repeat(50));
    }

    static ArrayList<Question> initializeQuizQuestions(String path) {
        ArrayList<Question> questions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String question = line.trim();

                List<String> answers = new ArrayList<>();
                for (int i = 0; i < 4; i++) {
                    String answer = reader.readLine();
                    if (answer != null) {
                        answers.add(answer.trim());
                    }
                }

                String correctLine = reader.readLine();
                if (correctLine == null) break;

                int correctAnswerIndex;
                try {
                    // Try to parse as number first
                    correctAnswerIndex = Integer.parseInt(correctLine.trim()) - 1;
                } catch (NumberFormatException e) {
                    // If not a number, treat as text and find index
                    correctAnswerIndex = answers.indexOf(correctLine.trim());
                    if (correctAnswerIndex == -1) {
                        System.out.println("Warning: Correct answer not found for: " + question);
                        correctAnswerIndex = 0;
                    }
                }

                Question q = new Question(question, answers, correctAnswerIndex);
                questions.add(q);
            }
        } catch (Exception e) {
            System.out.println("Error loading questions: " + e.getMessage());
        }

        return questions;
    }

    static ArrayList<Question> getRandomQuestions(ArrayList<Question> questions, int count) {
        if (questions.size() > count) {
            Collections.shuffle(questions);
            return new ArrayList<>(questions.subList(0, count));
        }
        return new ArrayList<>(questions);
    }

    static class Question {
        private final String questionText;
        private final List<String> answers;
        private final int correctAnsIdx;
        private int selectedAnswerIdx;

        public Question(String questionText, List<String> answers, int correctAnsIdx) {
            this.questionText = questionText;
            this.answers = answers;
            this.correctAnsIdx = correctAnsIdx;
            this.selectedAnswerIdx = -1;
        }

        public String getCorrectAnswer() {
            return answers.get(correctAnsIdx);
        }

        public int getSelectedAnswer() {
            return selectedAnswerIdx;
        }

        public boolean isCorrect() {
            return selectedAnswerIdx == correctAnsIdx;
        }

        public void display() {
            System.out.println(questionText);
            for (int i = 0; i < answers.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + answers.get(i));
            }
        }

        public void setSelectedAnswer(int idx) {
            if (idx >= 0 && idx < answers.size()) {
                this.selectedAnswerIdx = idx;
            }
        }
    }
}
