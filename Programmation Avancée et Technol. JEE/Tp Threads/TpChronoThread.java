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
    private long tempsPasse;
    private long tempsDebut;
    private boolean running;
    private JLabel labelTemps;
    private Timer timer;

    @Override
    public void run() {
        SwingUtilities.invokeLater(this::createWindow);
    }

    private void createWindow() {
        JFrame frame = new JFrame("Chronometre");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(12, 12));

        labelTemps = new JLabel("00:00:000", SwingConstants.CENTER);
        labelTemps.setFont(new Font("Monospaced", Font.BOLD, 48));
        frame.add(labelTemps, BorderLayout.CENTER);

        JButton boutonDemarrer = new JButton("Start");
        boutonDemarrer.addActionListener(event -> demarrer());

        JButton boutonPause = new JButton("Pause");
        boutonPause.addActionListener(event -> pause());

        JButton boutonStop = new JButton("Stop");
        boutonStop.addActionListener(event -> stop());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttons.add(boutonDemarrer);
        buttons.add(boutonPause);
        buttons.add(boutonStop);
        frame.add(buttons, BorderLayout.SOUTH);

        timer = new Timer(10, event -> afficherTemps());
        frame.setSize(420, 180);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void demarrer() {
        if (running) {
            return;
        }

        tempsDebut = System.currentTimeMillis();
        running = true;
        timer.start();
    }

    private void pause() {
        if (!running) {
            return;
        }

        tempsPasse = tempsPasse + (System.currentTimeMillis() - tempsDebut);
        timer.stop();
        running = false;
        afficherTemps();
    }

    private void stop() {
        timer.stop();
        running = false;
        tempsPasse = 0;
        labelTemps.setText("00:00:000");
    }

    private void afficherTemps() {
        long tempsTotal = tempsPasse;

        if (running) {
            tempsTotal = tempsTotal + (System.currentTimeMillis() - tempsDebut);
        }

        long minutes = tempsTotal / 60000;
        long secondes = (tempsTotal / 1000) % 60;
        long millisecondes = tempsTotal % 1000;

        labelTemps.setText(String.format("%02d:%02d:%03d",
                minutes, secondes, millisecondes));
    }

    public static void main(String[] args) {
        new Thread(new TpChronoThread()).start();
    }
}
