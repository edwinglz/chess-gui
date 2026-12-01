package chess; 

import java.awt.*;
import java.util.HashSet;
import java.util.Set;
import javax.swing.*;

public class chessGUI {
    private static final Set<PieceType> usedPieces = new HashSet<>();
    private static Figure activePiece = null;
    public static void main(String[] args) {
        // Executes runnable on AWT dispatch thread
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

        private static void createAndShowGUI() {
        // Initialize frame
        JFrame frame = new JFrame("Chess");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 900);

        // ===== Board panel =====
        JPanel boardContainerPanel = new JPanel(new GridLayout(8, 8)); // Panel contains 8 x 8 grid.

        //TILE COLORS FOR ACCURACY 
        Color lightSquare = new Color(240, 217, 181); // beige
        Color darkSquare  = new Color(181, 136, 99);  // brown
        // Build the 64 cells (each cell is a panel -> panels within panels)
        JPanel[][] boardCellArray = new JPanel[8][8]; // references to each board cell for later GUI updates
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JPanel boardCell = new JPanel(new GridBagLayout()); // GridBag ensures centering
                boolean isLight = (row + col) % 2 == 0;
                boardCell.setBackground(isLight ? lightSquare : darkSquare);
                boardCellArray[row][col] = boardCell; // Store reference
                boardContainerPanel.add(boardCell);
            }
        }
        frame.add(boardContainerPanel, BorderLayout.CENTER);

        // =====rows and columns  =====
        String[] rows = {"1", "2","3","4","5","6","7","8"};
        String[] columns = {"a", "b","c","d","e","f","g","h"};
        JComboBox<String> rowSelector = new JComboBox<>(rows);
        JComboBox<String> colSelector = new JComboBox<>(columns);

        //piece types
        String [] pieces = {"Rook","Pawn","Bishop","King","Knight","Queen"};
        JComboBox<String> pieceSelector = new JComboBox<>(pieces);

        //color
        String [] colors = {"white","black"};
        JComboBox<String> colorSelector = new JComboBox<>(colors);
        JButton placePieceButton = new JButton("Place Piece");
        JButton clearButton = new JButton("Clear Board");
        
        JButton checkWinButton = new JButton("Check Win");

        // ===== LIVE: Control panel (slide 15) =====
        JPanel controlPanel = new JPanel();

        controlPanel.add(new JLabel("Row:"));
        controlPanel.add(rowSelector);

        controlPanel.add(new JLabel("Column:"));
        controlPanel.add(colSelector);

        controlPanel.add(new JLabel("Piece Type:"));
        controlPanel.add(pieceSelector);

        controlPanel.add(new JLabel("Piece Color:"));
        controlPanel.add(colorSelector);

        controlPanel.add(placePieceButton);
        controlPanel.add(clearButton);

        controlPanel.add(checkWinButton);

        frame.add(controlPanel, BorderLayout.SOUTH);

       

        // ==== =====
        String [][] gameBoard = new String [8][8]; // Hold pieces for backend logic.

        // Listeners

        placePieceButton.addActionListener(e -> {
            int row = Integer.parseInt((String) rowSelector.getSelectedItem());
            int col = Integer.parseInt((String) colSelector.getSelectedItem());
            String selectedPiece = (String) pieceSelector.getSelectedItem();

            // Check if place is taken
            if (boardCellArray[row][col].getComponentCount() > 0) {
                JOptionPane.showMessageDialog(frame, "Place is not empty");
                return;
            }

            if (selectedPiece.equals("X")) {
                placeImage(boardCellArray, row, col, "images/x.png");
            } else if (selectedPiece.equals("O")) {
                placeImage(boardCellArray, row, col, "images/o.png");
            }
            String [] options = {"Continue", "Undo"}; // Custom labels
            int choice = JOptionPane.showOptionDialog(
                frame, // parent component
                "Placed " + selectedPiece + " at " + row + ", " + col, // Message
                "Confirm Move", // title of box
                JOptionPane.YES_NO_OPTION, // type of option set
                JOptionPane.QUESTION_MESSAGE, // Type of message (info, warning, etc.)
                null, // custom icon
                options, // array of button labels
                options[0] // default selected option.
            );

            switch (choice) {
                case 0:
                    gameBoard[row][col] = selectedPiece;
                    return;
                case 1:
                    boardCellArray[row][col].removeAll();
                    boardCellArray[row][col].revalidate();
                    boardCellArray[row][col].repaint();
                    gameBoard[row][col] = null;
            }
        });

        clearButton.addActionListener(e -> {
            for(int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    boardCellArray[row][col].removeAll();
                    boardCellArray[row][col].revalidate();
                    boardCellArray[row][col].repaint();
                    gameBoard[row][col] = null;
                }
            }
            JOptionPane.showMessageDialog(frame, "Board Cleared!");
        });

        // checkWinButton.addActionListener(e -> {
        //     WinChecker winCheckerObject = new WinChecker(gameBoard);
        //     if (winCheckerObject.checkWin("X")) {
        //         JOptionPane.showMessageDialog(frame, "X Wins!");
        //     } else if (winCheckerObject.checkWin("O")) {
        //         JOptionPane.showMessageDialog(frame, "O Wins!");
        //     } else {
        //         JOptionPane.showMessageDialog(frame, "No win.");
        //     }
        // });
        // TODO (slide 27): checkWinButton listener using WinChecker

        frame.setVisible(true);
    }

    // ===== Image helper (slide 17) =====
    // Images live in images/x.png and images/o.png
    private static void placeImage(JPanel[][] boardCellArray, int row, int col, String imagePath) {
        boardCellArray[row][col].removeAll(); // Clear previous content

        // resize image to fit the cell
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel pieceLabel = new JLabel(scaledIcon);
        boardCellArray[row][col].add(pieceLabel);
        boardCellArray[row][col].revalidate();
        boardCellArray[row][col].repaint();
    }
}