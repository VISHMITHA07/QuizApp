import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame implements ActionListener {

    String[] questions = {
        "Which playground equipment is blue?",
        "How many children are playing in the front?",
        "Which child is on the swing?",
        "What shape is the hopscotch game?",
        "Which equipment is yellow?",
        "How many kids are wearing hats?",
        "Which child is holding a ball?",
        "What color is the slide?"
    };

    String[][] options = {
        {"Slide", "Seesaw", "Swing", "Roundabout"},
        {"2", "3", "4", "5"},
        {"Child in red cape", "Child in blue shirt", "Child in green", "Child on yellow horse"},
        {"Rectangle", "Circle", "Square", "Triangle"},
        {"Slide", "Seesaw", "Swing", "Roundabout"},
        {"1", "2", "3", "4"},
        {"Child in red cape", "Child in blue shirt", "Child in green", "Child on yellow horse"},
        {"Red", "Yellow", "Blue", "Green"}
    };

    int[] answers = {0, 2, 1, 2, 3, 1, 2, 1};
    int index = 0;
    int score = 0;

    JLabel questionLabel;
    JButton[] optionButtons = new JButton[4];
    JButton nextButton;

    public QuizApp() {
        setTitle("Kids Quiz App");
        setSize(850, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        ImageIcon icon = new ImageIcon("C:\\Users\\HP\\Downloads\\pngtree-kids-nature-rainbow-plants-vector-png-image_12537076.jpg");
        Image img = icon.getImage().getScaledInstance(850, 300, Image.SCALE_SMOOTH);
        icon = new ImageIcon(img);
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, Color.GRAY));
        add(imageLabel, BorderLayout.NORTH);

        JPanel quizPanel = new JPanel();
        quizPanel.setLayout(new BorderLayout());
        quizPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        quizPanel.setBackground(Color.WHITE);

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        questionLabel.setForeground(new Color(25, 25, 112));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        quizPanel.add(questionLabel, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(4, 1, 10, 10));
        optionsPanel.setBackground(Color.WHITE);

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 18));
            optionButtons[i].setBackground(new Color(173, 216, 230));
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].addActionListener(this);
            optionsPanel.add(optionButtons[i]);
        }

        quizPanel.add(optionsPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Arial", Font.BOLD, 18));
        nextButton.setBackground(new Color(60, 179, 113));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusPainted(false);
        nextButton.addActionListener(e -> nextQuestion());
        JPanel nextPanel = new JPanel();
        nextPanel.setBackground(Color.WHITE);
        nextPanel.add(nextButton);
        quizPanel.add(nextPanel, BorderLayout.SOUTH);

        add(quizPanel, BorderLayout.CENTER);

        loadQuestion();
        setVisible(true);
    }

    void loadQuestion() {
        if (index < questions.length) {
            questionLabel.setText((index + 1) + ". " + questions[index]);
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[index][i]);
                optionButtons[i].setEnabled(true);
            }
        } else {
            String message;
            if (score == questions.length) {
                message = "🎉 Congratulations! You successfully completed the quiz! Score: " + score + "/" + questions.length;
            } else {
                message = "Your score: " + score + "/" + questions.length + "\nTry again to get full marks!";
            }
            JOptionPane.showMessageDialog(this, message, "Quiz Completed", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }

    void nextQuestion() {
        index++;
        loadQuestion();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 4; i++) {
            if (e.getSource() == optionButtons[i]) {
                if (i == answers[index]) score++;
                for (JButton btn : optionButtons) btn.setEnabled(false);
                break;
            }
        }
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}
