package tictactoe;

import javax.swing.*;
import java.awt.*;

public class TicTacToe extends JFrame {

    private JButton[][] buttons;

    private JLabel statusLabel;
    private JLabel scoreLabel;

    private GameBoard gameBoard;

    private Player playerX;
    private Player playerO;

    private Player currentPlayer;

    public TicTacToe() {

        playerX = new Player("Player X", 'X');
        playerO = new Player("Player O", 'O');

        gameBoard = new GameBoard();

        buttons = new JButton[3][3];

        currentPlayer = playerX;

        initializeGUI();
    }

    private void initializeGUI() {

        setTitle("Tic-Tac-Toe Game");

        setSize(500, 650);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // =========================
        // TOP PANEL
        // =========================

        JPanel topPanel = new JPanel();

        topPanel.setLayout(new GridLayout(2, 1));

        statusLabel = new JLabel(
                "Player X's Turn",
                SwingConstants.CENTER
        );

        statusLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        scoreLabel = new JLabel(
                "X: 0     O: 0",
                SwingConstants.CENTER
        );

        scoreLabel.setFont(
                new Font("Arial", Font.PLAIN, 20)
        );

        topPanel.add(statusLabel);
        topPanel.add(scoreLabel);

        add(topPanel, BorderLayout.NORTH);

        // =========================
        // GAME BOARD
        // =========================

        JPanel boardPanel = new JPanel();

        boardPanel.setLayout(
                new GridLayout(3, 3, 5, 5)
        );

        boardPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                JButton button = new JButton();

                button.setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                60
                        )
                );

                button.setFocusPainted(false);

                final int r = row;
                final int c = col;

                button.addActionListener(
                        e -> handleMove(r, c)
                );

                buttons[row][col] = button;

                boardPanel.add(button);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        // =========================
        // BOTTOM PANEL
        // =========================

        JPanel bottomPanel = new JPanel();

        JButton newGameButton =
                new JButton("New Game");

        JButton resetScoreButton =
                new JButton("Reset Score");

        newGameButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        resetScoreButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        newGameButton.addActionListener(
                e -> startNewGame()
        );

        resetScoreButton.addActionListener(
                e -> resetScore()
        );

        bottomPanel.add(newGameButton);

        bottomPanel.add(resetScoreButton);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // =========================
    // HANDLE MOVE
    // =========================

    private void handleMove(int row, int col) {

        if (!gameBoard.makeMove(
                row,
                col,
                currentPlayer.getSymbol()
        )) {

            JOptionPane.showMessageDialog(
                    this,
                    "This cell is already occupied!",
                    "Invalid Move",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        buttons[row][col].setText(
                String.valueOf(
                        currentPlayer.getSymbol()
                )
        );

        // Check winner
        if (gameBoard.checkWinner(
                currentPlayer.getSymbol()
        )) {

            currentPlayer.increaseScore();

            updateScore();

            statusLabel.setText(
                    currentPlayer.getName()
                            + " Wins!"
            );

            disableBoard();

            JOptionPane.showMessageDialog(
                    this,
                    currentPlayer.getName()
                            + " wins the game!",
                    "Game Over",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        // Check draw
        if (gameBoard.isFull()) {

            statusLabel.setText("Game Draw!");

            disableBoard();

            JOptionPane.showMessageDialog(
                    this,
                    "The game is a draw!",
                    "Game Over",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        // Switch player
        switchPlayer();
    }

    // =========================
    // SWITCH PLAYER
    // =========================

    private void switchPlayer() {

        if (currentPlayer == playerX) {

            currentPlayer = playerO;

        } else {

            currentPlayer = playerX;
        }

        statusLabel.setText(
                currentPlayer.getName()
                        + "'s Turn"
        );
    }

    // =========================
    // NEW GAME
    // =========================

    private void startNewGame() {

        gameBoard.resetBoard();

        currentPlayer = playerX;

        statusLabel.setText(
                "Player X's Turn"
        );

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                buttons[row][col].setText("");

                buttons[row][col].setEnabled(true);
            }
        }
    }

    // =========================
    // DISABLE BOARD
    // =========================

    private void disableBoard() {

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                buttons[row][col].setEnabled(false);
            }
        }
    }

    // =========================
    // UPDATE SCORE
    // =========================

    private void updateScore() {

        scoreLabel.setText(
                "X: " + playerX.getScore()
                        + "     O: "
                        + playerO.getScore()
        );
    }

    // =========================
    // RESET SCORE
    // =========================

    private void resetScore() {

        playerX.resetScore();

        playerO.resetScore();

        updateScore();

        startNewGame();
    }

    // =========================
    // MAIN METHOD
    // =========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new TicTacToe()
        );
    }
}