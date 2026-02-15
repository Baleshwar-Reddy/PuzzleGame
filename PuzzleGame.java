import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JButton; 
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities; 

public class PuzzleGame extends JFrame implements ActionListener {

    private JButton[][] buttons = new JButton[3][3];
    private int emptyRow, emptyCol;
    private JLabel moveLabel;
    private int moveCount = 0;

    public PuzzleGame() {
        setTitle("8 Puzzle Game 🧩");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        moveLabel = new JLabel("Moves: 0", SwingConstants.CENTER);
        moveLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(moveLabel, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));
        add(panel, BorderLayout.CENTER);

        List<Integer> numbers = getShuffledNumbers();

        int index = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int number = numbers.get(index++);
                JButton btn = new JButton(number == 0 ? "" : String.valueOf(number));
                btn.setFont(new Font("Arial", Font.BOLD, 32));
                btn.addActionListener(this);

                buttons[i][j] = btn;
                panel.add(btn);

                if (number == 0) {
                    emptyRow = i;
                    emptyCol = j;
                }
            }
        }
    }

    private List<Integer> getShuffledNumbers() {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i <= 8; i++) numbers.add(i);
        Collections.shuffle(numbers);
        return numbers;
    }

    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        int r = 0, c = 0;
        boolean found = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (buttons[i][j] == clicked) {
                    r = i;
                    c = j;
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if ((Math.abs(r - emptyRow) == 1 && c == emptyCol) ||
            (Math.abs(c - emptyCol) == 1 && r == emptyRow)) {

            buttons[emptyRow][emptyCol].setText(clicked.getText());
            clicked.setText("");

            emptyRow = r;
            emptyCol = c;

            moveCount++;
            moveLabel.setText("Moves: " + moveCount);

            if (isWon()) {
                JOptionPane.showMessageDialog(this, 
                    "🎉 Congratulations! You solved it in " + moveCount + " Moves!");
            }
        }
    }

    private boolean isWon() {
        int value = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                String text = buttons[i][j].getText();
                if (i == 2 && j == 2 && text.equals("")) return true;
                if (!text.equals(String.valueOf(value++))) return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PuzzleGame().setVisible(true));
    }
}