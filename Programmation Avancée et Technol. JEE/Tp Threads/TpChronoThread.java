import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class TpChronoThread implements Runnable {
    private long elapsedNanos;
    private long startedAt;
    private boolean running;
    private JLabel timeLabel;
    private JButton startButton;
    private JButton pauseButton;
    private Timer timer;

    @Override
    public void run() {
        SwingUtilities.invokeLater(this::createWindow);
    }

    private void createWindow() {
        JFrame frame = new JFrame("Chronomètre");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(12, 12));

        timeLabel = new JLabel("00:00:00.00", SwingConstants.CENTER);
        timeLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 48));
        frame.add(timeLabel, BorderLayout.CENTER);

        startButton = new JButton("Start");
        startButton.addActionListener(event -> start());

        pauseButton = new JButton("Pause");
        pauseButton.addActionListener(event -> pause());

        JButton stopButton = new JButton("Stop");
        stopButton.addActionListener(event -> stop());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttons.add(startButton);
        buttons.add(pauseButton);
        buttons.add(stopButton);
        frame.add(buttons, BorderLayout.SOUTH);

        timer = new Timer(10, event -> updateTime());
        frame.setSize(420, 180);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void start() {
        if (running) {
            return;
        }
        startedAt = System.nanoTime();
        running = true;
        timer.start();
    }

    private void pause() {
        if (!running) {
            return;
        }
        elapsedNanos += System.nanoTime() - startedAt;
        timer.stop();
        running = false;
        updateTime();
    }

    private void stop() {
        timer.stop();
        running = false;
        elapsedNanos = 0;
        timeLabel.setText("00:00:00.00");
    }

    private void updateTime() {
        long totalMillis = (elapsedNanos
                + (running ? System.nanoTime() - startedAt : 0)) / 1_000_000;
        long hours = totalMillis / 3_600_000;
        long minutes = totalMillis / 60_000 % 60;
        long seconds = totalMillis / 1_000 % 60;
        long hundredths = totalMillis / 10 % 100;
        timeLabel.setText(String.format("%02d:%02d:%02d.%02d",
                hours, minutes, seconds, hundredths));
    }

    public static void main(String[] args) {
        new Thread(new TpChronoThread()).start();
    }
}
