import java.io.*;
import java.util.*;

public class QuizManager {
    private List<Question> questions;
    private int currentQuestionIndex;
    private int score;

    public QuizManager() {
        questions = new ArrayList<>();
        currentQuestionIndex = 0;
        score = 0;
    }

    public void loadQuestionsFromFile(String fileName) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length == 6) {
                String questionText = parts[0];
                String[] options = {parts[1], parts[2], parts[3], parts[4]};
                int correctAnswer = Integer.parseInt(parts[5]);
                questions.add(new Question(questionText, options, correctAnswer));
            }
        }

        br.close();
    }

    public Question getCurrentQuestion() {
        if (currentQuestionIndex < questions.size()) {
            return questions.get(currentQuestionIndex);
        }
        return null;
    }

    public void checkAnswer(int selectedOption) {
        Question current = getCurrentQuestion();
        if (current != null && selectedOption == current.getCorrectAnswer()) {
            score++;
        }
    }

    public void nextQuestion() {
        currentQuestionIndex++;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return questions.size();
    }
    public int getWrongAnswers() {
    return getTotalQuestions() - score;
    }

    public double getPercentage() {
        if (getTotalQuestions() == 0) return 0;
        return (score * 100.0) / getTotalQuestions();
    }

    public int getCurrentQuestionNumber() {
        return currentQuestionIndex + 1;
    }
}

