import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class BattleshipGUI extends JFrame {
    private final BattleshipGame game;
    private final JButton[][] buttons = new JButton[BattleshipBoard.SIZE][BattleshipBoard.SIZE];
    private final JLabel missLabel = new JLabel("Miss: 0");
    private final JLabel strikeLabel = new JLabel("Strike: 0");
    private final JLabel totalMissLabel = new JLabel("Total Miss: 0");
    private final JLabel totalHitLabel = new JLabel("Total Hit: 0");

    public BattleshipGUI() {
        game = new BattleshipGame();
        initGUI();
    }

    private void initGUI() {
        setTitle("Battleship");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("BATTLESHIP", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 28));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(BattleshipBoard.SIZE, BattleshipBoard.SIZE, 1,1));
        center.setBackground(Color.BLACK);

        for (int r = 0; r < BattleshipBoard.SIZE; r++) {
            for (int c = 0; c < BattleshipBoard.SIZE; c++) {
                JButton b = new JButton("~");
                b.setBackground(new Color(173, 216, 230)); // light blue
                b.setOpaque(true);
                b.setBorderPainted(false);
                final int rr = r, cc = c;
                b.addActionListener((ActionEvent e) -> handleFire(rr, cc));
                buttons[r][c] = b;
                center.add(b);
            }
        }

        add(center, BorderLayout.CENTER);

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        missLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        strikeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        totalMissLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        totalHitLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        right.add(missLabel);
        right.add(Box.createRigidArea(new Dimension(0,8)));
        right.add(strikeLabel);
        right.add(Box.createRigidArea(new Dimension(0,8)));
        right.add(totalMissLabel);
        right.add(Box.createRigidArea(new Dimension(0,8)));
        right.add(totalHitLabel);
        right.add(Box.createRigidArea(new Dimension(0,20)));

        JButton playAgain = new JButton("Play Again");
        playAgain.setAlignmentX(Component.CENTER_ALIGNMENT);
        playAgain.addActionListener(e -> {
            int opt = JOptionPane.showConfirmDialog(this, "Start a new game?", "Play Again", JOptionPane.YES_NO_OPTION);
            if (opt == JOptionPane.YES_OPTION) {
                game.reset();
                refreshBoard(true);
                updateLabels();
            }
        });

        JButton quit = new JButton("Quit");
        quit.setAlignmentX(Component.CENTER_ALIGNMENT);
        quit.addActionListener(e -> {
            int opt = JOptionPane.showConfirmDialog(this, "Quit game?", "Quit", JOptionPane.YES_NO_OPTION);
            if (opt == JOptionPane.YES_OPTION) System.exit(0);
        });

        right.add(playAgain);
        right.add(Box.createRigidArea(new Dimension(0,8)));
        right.add(quit);

        add(right, BorderLayout.EAST);

        setSize(900, 700);
        setLocationRelativeTo(null);
        refreshBoard(true);
        setVisible(true);
    }

    private void handleFire(int r, int c) {
        BattleshipGame.MoveOutcome out = game.processMove(r, c);
        switch (out) {
            case ALREADY:
                JOptionPane.showMessageDialog(this, "Cell already fired upon.");
                return;
            case MISS:
                markMiss(r, c);
                break;
            case HIT:
                markHit(r, c);
                break;
            case SUNK:
                markHit(r, c);
                JOptionPane.showMessageDialog(this, "Ship sunk!");
                break;
            case WIN:
                markHit(r, c);
                updateLabels();
                JOptionPane.showMessageDialog(this, "All ships sunk! You win!");
                promptReplay();
                return;
            case LOSE:
                markMiss(r, c);
                updateLabels();
                JOptionPane.showMessageDialog(this, "Three strikes reached. You lose!");
                promptReplay();
                return;
        }
        updateLabels();
    }

    private void markMiss(int r, int c) {
        JButton b = buttons[r][c];
        b.setText("M");
        b.setBackground(Color.YELLOW);
        b.setEnabled(false);
    }

    private void markHit(int r, int c) {
        JButton b = buttons[r][c];
        b.setText("X");
        b.setBackground(Color.RED);
        b.setEnabled(false);
    }

    private void refreshBoard(boolean resetButtons) {
        BattleshipBoard board = game.getBoard();
        for (int r = 0; r < BattleshipBoard.SIZE; r++) {
            for (int c = 0; c < BattleshipBoard.SIZE; c++) {
                JButton b = buttons[r][c];
                if (resetButtons) {
                    b.setText("~");
                    b.setBackground(new Color(173,216,230));
                    b.setEnabled(true);
                } else {
                    Cell cell = board.getCell(r,c);
                    if (cell.isHit()) {
                        if (cell.hasShip()) { b.setText("X"); b.setBackground(Color.RED); b.setEnabled(false); }
                        else { b.setText("M"); b.setBackground(Color.YELLOW); b.setEnabled(false); }
                    } else {
                        b.setText("~"); b.setBackground(new Color(173,216,230)); b.setEnabled(true);
                    }
                }
            }
        }
        updateLabels();
    }

    private void updateLabels() {
        missLabel.setText("Miss: " + game.getMissCounter());
        strikeLabel.setText("Strike: " + game.getStrikeCounter());
        totalMissLabel.setText("Total Miss: " + game.getTotalMiss());
        totalHitLabel.setText("Total Hit: " + game.getTotalHit());
    }

    private void promptReplay() {
        int opt = JOptionPane.showConfirmDialog(this, "Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            game.reset();
            refreshBoard(true);
            updateLabels();
        } else {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BattleshipGUI::new);
    }
}
