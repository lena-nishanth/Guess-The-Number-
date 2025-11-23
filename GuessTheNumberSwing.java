import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class GuessTheNumberSwing {
    private static int numberToGuess;
    private static int attempts;
    private static int maxAttempts;
    private static int range;
    private static boolean guessedCorrectly;

    private static JFrame frame;
    private static JTextField guessField;
    private static JTextArea outputArea;
    private static JButton submitButton;
    private static JButton playAgainButton;
    private static JLabel imageLabel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            frame = new JFrame("Guess the Number Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 400);
            frame.setLayout(new BorderLayout());

            // Background color panel
            JPanel panel = new JPanel();
            panel.setBackground(Color.CYAN);
            frame.add(panel, BorderLayout.CENTER);

            // Title
            JLabel titleLabel = new JLabel("Welcome to 'Guess the Number'!", JLabel.CENTER);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
            panel.add(titleLabel, BorderLayout.NORTH);

            // Image panel
            imageLabel = new JLabel(new ImageIcon("your-image-path.jpg")); // Place your image path here
            panel.add(imageLabel, BorderLayout.EAST);

            // Output area for guesses
            outputArea = new JTextArea(8, 30);
            outputArea.setEditable(false);
            outputArea.setFont(new Font("Arial", Font.PLAIN, 14));
            panel.add(new JScrollPane(outputArea), BorderLayout.SOUTH);

            // Difficulty selection
            JPanel difficultyPanel = new JPanel();
            difficultyPanel.setLayout(new FlowLayout());
            String[] difficulties = {"Easy (1-10)", "Medium (1-50)", "Hard (1-100)"};
            JComboBox<String> difficultyCombo = new JComboBox<>(difficulties);
            difficultyPanel.add(new JLabel("Select Difficulty:"));
            difficultyPanel.add(difficultyCombo);
            panel.add(difficultyPanel, BorderLayout.WEST);

            // Guess input
            JPanel guessPanel = new JPanel();
            guessField = new JTextField(10);
            submitButton = new JButton("Submit Guess");

            guessPanel.add(new JLabel("Enter your guess: "));
            guessPanel.add(guessField);
            guessPanel.add(submitButton);
            panel.add(guessPanel, BorderLayout.CENTER);

            // Play again button (hidden initially)
            playAgainButton = new JButton("Play Again");
            playAgainButton.setVisible(false);
            panel.add(playAgainButton, BorderLayout.SOUTH);

            // Action listeners
            difficultyCombo.addActionListener(e -> {
                String selectedDifficulty = (String) difficultyCombo.getSelectedItem();
                setDifficulty(selectedDifficulty);
            });

            submitButton.addActionListener(e -> handleGuess());

            playAgainButton.addActionListener(e -> resetGame());

            frame.setVisible(true);
        });
    }

    private static void setDifficulty(String selectedDifficulty) {
        switch (selectedDifficulty) {
            case "Easy (1-10)":
                range = 10;
                maxAttempts = 5;
                break;
            case "Medium (1-50)":
                range = 50;
                maxAttempts = 7;
                break;
            case "Hard (1-100)":
                range = 100;
                maxAttempts = 10;
                break;
        }

        Random random = new Random();
        numberToGuess = random.nextInt(range) + 1;
        attempts = 0;
        guessedCorrectly = false;
        outputArea.setText("Guess the number between 1 and " + range + ". You have " + maxAttempts + " attempts.");
        submitButton.setEnabled(true);
    }

    private static void handleGuess() {
        String input = guessField.getText();
        try {
            int playerGuess = Integer.parseInt(input);
            if (playerGuess < 1 || playerGuess > range) {
                outputArea.append("\nPlease enter a valid number between 1 and " + range + ".");
                return;
            }

            attempts++;
            if (playerGuess < numberToGuess) {
                outputArea.append("\nToo Low!");
            } else if (playerGuess > numberToGuess) {
                outputArea.append("\nToo High!");
            } else {
                guessedCorrectly = true;
                outputArea.append("\nCorrect! You've guessed the number in " + attempts + " attempts.");
                submitButton.setEnabled(false);
                playAgainButton.setVisible(true);
            }

            if (attempts >= maxAttempts && !guessedCorrectly) {
                outputArea.append("\nSorry, you've used all your attempts! The number was: " + numberToGuess);
                submitButton.setEnabled(false);
                playAgainButton.setVisible(true);
            }

        } catch (NumberFormatException e) {
            outputArea.append("\nPlease enter a valid integer.");
        }
    }

    private static void resetGame() {
        outputArea.setText("");
        guessField.setText("");
        playAgainButton.setVisible(false);
        submitButton.setEnabled(true);
    }
}
