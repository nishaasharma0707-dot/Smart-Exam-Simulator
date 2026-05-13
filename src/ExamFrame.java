import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import javax.swing.*;

public class ExamFrame extends JFrame implements ActionListener {
    private QuizManager quizManager;

    private JLabel questionLabel;
    private JLabel timerLabel;
    private JRadioButton option1, option2, option3, option4;
    private ButtonGroup group;
    private JButton nextButton, submitButton;
    private String studentName;
    private String category;

    private TimerThread timerThread;

    public ExamFrame(String studentname, String category) {
        this.studentName = studentname;
        this.category = category;
        quizManager = new QuizManager();


        try {
            quizManager.loadQuestionsFromFile("questions.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading questions file.");
            System.exit(0);
        }

        setTitle("Smart Exam Simulator");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        timerLabel = new JLabel("Time Left: ");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 26));
        timerLabel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
        add(timerLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.setLayout(new GridLayout(6, 1));

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 24));

        option1 = new JRadioButton();
        option2 = new JRadioButton();
        option3 = new JRadioButton();
        option4 = new JRadioButton();
        Font optionFont = new Font("Arial", Font.PLAIN, 20);
        option1.setFont(optionFont);
        option2.setFont(optionFont);
        option3.setFont(optionFont);
        option4.setFont(optionFont);

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        centerPanel.add(questionLabel);
        centerPanel.add(option1);
        centerPanel.add(option2);
        centerPanel.add(option3);
        centerPanel.add(option4);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        nextButton = new JButton("Next");
        submitButton = new JButton("Submit");

        nextButton.setFont(new Font("Arial", Font.BOLD, 18));
        submitButton.setFont(new Font("Arial", Font.BOLD, 18));

        nextButton.addActionListener(this);
        submitButton.addActionListener(this);

        bottomPanel.add(nextButton);
        bottomPanel.add(submitButton);

        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestion();

        timerThread = new TimerThread(120, timerLabel, this::submitQuiz);
        timerThread.start();

        setVisible(true);
    }

    private void loadQuestion() {
        Question q = quizManager.getCurrentQuestion();
        if (q != null) {
            questionLabel.setText("Q" + quizManager.getCurrentQuestionNumber() + ": " + q.getQuestionText());
            String[] options = q.getOptions();
            option1.setText("1. " + options[0]);
            option2.setText("2. " + options[1]);
            option3.setText("3. " + options[2]);
            option4.setText("4. " + options[3]);
            group.clearSelection();
        }
    }

    private int getSelectedOption() {
        if (option1.isSelected()) return 1;
        if (option2.isSelected()) return 2;
        if (option3.isSelected()) return 3;
        if (option4.isSelected()) return 4;
        return -1;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            int selected = getSelectedOption();

            if (selected == -1) {
                JOptionPane.showMessageDialog(this, "Please select an answer.");
                return;
            }

            quizManager.checkAnswer(selected);
            quizManager.nextQuestion();

            if (quizManager.getCurrentQuestion() != null) {
                loadQuestion();
            } else {
                submitQuiz();
            }
        }

        if (e.getSource() == submitButton) {
            int selected = getSelectedOption();
            if (selected != -1 && quizManager.getCurrentQuestion() != null) {
                quizManager.checkAnswer(selected);
            }
            submitQuiz();
        }
    }

    private void submitQuiz() {
    if (timerThread != null && timerThread.isAlive()) {
        timerThread.interrupt();
    }

    int correct = quizManager.getScore();
    int total = quizManager.getTotalQuestions();
    int wrong = total - correct;
    double percentage = (correct * 100.0) / total;

    saveResultToFile(correct, total, wrong, percentage);

    String message = "===== RESULT =====\n\n"
            + "Student Name: " + studentName + "\n"
            + "Total Questions: " + total + "\n"
            + "Correct Answers: " + correct + "\n"
            + "Wrong Answers: " + wrong + "\n"
            + String.format("Percentage: %.2f%%", percentage);

    JOptionPane.showMessageDialog(this, message, "Result", JOptionPane.INFORMATION_MESSAGE);

    System.exit(0);
}
private void saveResultToFile(int correct, int total, int wrong, double percentage) {
    try {
        java.io.FileWriter fw = new java.io.FileWriter("results.txt", true);

        fw.write("Student Name: " + studentName + "\n");
        fw.write("Category: " + category + "\n");
        fw.write("Score: " + correct + "/" + total + "\n");
        fw.write("Wrong Answers: " + wrong + "\n");
        fw.write(String.format("Percentage: %.2f%%\n", percentage));
        fw.write("-----------------------------\n");

        fw.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Result could not be saved.");
    }
}

}

