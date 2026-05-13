import java.awt.*;
import javax.swing.*;

public class WelcomeFrame extends JFrame {
    private JTextField nameField;
    private JComboBox<String> categoryBox;
    private JButton startButton;
    private JButton historyButton;

    public WelcomeFrame() {
        setTitle("Welcome - Smart Exam Simulator");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 10, 10));

        JLabel titleLabel = new JLabel("Smart Exam Simulator", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));

        nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 18));

        categoryBox = new JComboBox<>(new String[]{"Java", "OOP", "Aptitude"});
        categoryBox.setFont(new Font("Arial", Font.PLAIN, 18));

        startButton = new JButton("Start Exam");
        startButton.setFont(new Font("Arial", Font.BOLD, 18));

        historyButton = new JButton("View Result History");
        historyButton.setFont(new Font("Arial", Font.BOLD, 18));

        add(titleLabel);
        add(new JLabel("Enter Student Name:", SwingConstants.CENTER));
        add(nameField);
        add(categoryBox);
        add(startButton);
        add(historyButton);

        startButton.addActionListener(e -> {
            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your name.");
                return;
            }

            String category = categoryBox.getSelectedItem().toString();

            dispose();
            new ExamFrame(name, category);
        });

        historyButton.addActionListener(e -> new ResultHistoryFrame());
        setVisible(true);
    }
}