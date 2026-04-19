import javax.swing.*;

public class TimerThread extends Thread {
    private int timeLeft;
    private JLabel timerLabel;
    private Runnable onTimeUp;

    public TimerThread(int timeLeft, JLabel timerLabel, Runnable onTimeUp) {
        this.timeLeft = timeLeft;
        this.timerLabel = timerLabel;
        this.onTimeUp = onTimeUp;
    }

    public void run() {
        try {
            while (timeLeft >= 0) {
                final int displayTime = timeLeft;
                SwingUtilities.invokeLater(() ->
                    timerLabel.setText("Time Left: " + displayTime + " sec")
                );

                Thread.sleep(1000);
                timeLeft--;
            }

            SwingUtilities.invokeLater(onTimeUp);
        } catch (InterruptedException e) {
            System.out.println("Timer interrupted.");
        }
    }
}

