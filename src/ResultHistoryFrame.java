import java.awt.*;
import java.io.*;
import javax.swing.*;

public class ResultHistoryFrame extends JFrame {
    public ResultHistoryFrame() {
        setTitle("Result History");
        setSize(600, 500);
        setLocationRelativeTo(null);

        JTextArea resultArea = new JTextArea();
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        resultArea.setEditable(false);

        try {
            BufferedReader br = new BufferedReader(new FileReader("results.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                resultArea.append(line + "\n");
            }
            br.close();
        } catch (Exception e) {
            resultArea.setText("No result history found yet.");
        }

        JScrollPane scrollPane = new JScrollPane(resultArea);
        add(scrollPane);

        setVisible(true);
    }
}