import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PersonalizedClickTracker extends JFrame {

    private int counter = 0;
    private final int birthDayIncrement;
    private final String name;

    private JLabel nameLabel;
    private JLabel counterLabel;
    private JButton clickButton;
    private JButton resetButton;

    public PersonalizedClickTracker() {
        // Initialize details
        this.name = "jhon raven saberon";
        // Requirement: use Integer.parseInt()
        this.birthDayIncrement = Integer.parseInt("10"); // September 10

        setupUI();
    }

    // User-defined method 1
    private void setupUI() {
        setTitle("Personalized Click Tracker");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        // Requirement: use String.toUpperCase()
        nameLabel = new JLabel("Name: " + name.toUpperCase(), SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));

        counterLabel = new JLabel("Counter: " + counter, SwingConstants.CENTER);
        counterLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        clickButton = new JButton("Click Me!");
        clickButton.setFont(new Font("Arial", Font.BOLD, 14));
        clickButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                incrementCounter();
            }
        });

        resetButton = new JButton("Reset");
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetCounter();
            }
        });

        add(nameLabel);
        add(counterLabel);
        add(clickButton);
        add(resetButton);

        setLocationRelativeTo(null);
    }

    // User-defined method 2
    private void incrementCounter() {
        counter += birthDayIncrement;
        updateUIState();
    }

    // User-defined method 3
    private void resetCounter() {
        counter = 0;
        updateUIState();
    }

    // User-defined method 4
    private void updateUIState() {
        counterLabel.setText("Counter: " + counter);

        // Requirement: Include conditional UI changes (button text change)
        if (counter == 0) {
            clickButton.setText("Click Me!");
        } else if (counter < 50) {
            clickButton.setText("Keep Going!");
        } else if (counter < 100) {
            clickButton.setText("You're halfway there!");
        } else {
            clickButton.setText("Wow, so many clicks!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PersonalizedClickTracker().setVisible(true);
            }
        });
    }
}
