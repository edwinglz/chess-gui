package chess; 

import java.awt.*;
import java.util.HashSet;
import java.util.Set;
import javax.swing.*;



public class chessGUI {

    private static final Set<String> usedPieces = new HashSet<>();
    private static Figure activePiece = null;
    public static void main(String[] args) {
        // Executes runnable on AWT dispatch thread
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

        private static void createAndShowGUI() {
        // Initialize frame
        JFrame frame = new JFrame("Chess");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);

        // ===== Board panel =====
        JPanel boardContainerPanel = new JPanel(new GridLayout(9, 9));

        //TILE COLORS FOR ACCURACY
        Color lightSquare = new Color(240, 217, 181); // beige
        Color darkSquare  = new Color(181, 136, 99);  // brown
        Font labelFont    = new Font("SansSerif", Font.BOLD, 16);

        // Build the 64 cells (each cell is a panel -> panels within panels)
        JPanel[][] boardCellArray = new JPanel[8][8]; // references to each board cell for later GUI updates
        String[] colLabels = {"a", "b", "c", "d", "e", "f", "g", "h"};

        for (int row = 0; row < 8; row++) {
            // Left row labels: top row is "8", bottom row is "1"
            JLabel rowLabel = new JLabel(String.valueOf(8 - row), SwingConstants.CENTER);
            rowLabel.setFont(labelFont);
            boardContainerPanel.add(rowLabel);

            for (int col = 0; col < 8; col++) {
                JPanel boardCell = new JPanel(new GridBagLayout()); // GridBag ensures centering
                boolean isLight = (row + col) % 2 == 0;
                boardCell.setBackground(isLight ? lightSquare : darkSquare);
                boardCellArray[row][col] = boardCell; // Store reference
                boardContainerPanel.add(boardCell);
            }
        }

        // Bottom-left corner spacer, followed by column labels "a" through "h"
        boardContainerPanel.add(new JLabel(""));
        for (String colName : colLabels) {
            JLabel colLabel = new JLabel(colName, SwingConstants.CENTER);
            colLabel.setFont(labelFont);
            boardContainerPanel.add(colLabel);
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
        
        JButton exitButton = new JButton("Exit");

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

        controlPanel.add(exitButton);

        //frame.add(controlPanel, BorderLayout.SOUTH);
        
        //target coordinates buttons

        JComboBox<String> targetColSelector = new JComboBox<>(columns);
        JComboBox<String> targetRowSelector = new JComboBox<>(rows);
        JButton moveButton = new JButton("Move Piece");

        JPanel movePanel = new JPanel();

        movePanel.add(new JLabel("Target Row:"));
        movePanel.add(targetRowSelector);
        movePanel.add(new JLabel("Target Column:"));
        movePanel.add(targetColSelector);
        
        movePanel.add(moveButton);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
        bottomPanel.add(controlPanel);
        bottomPanel.add(movePanel);
        //adding both panels
        frame.add(bottomPanel, BorderLayout.SOUTH);
       

        
        // Listeners

        placePieceButton.addActionListener(e -> {
            if (activePiece != null){
                JOptionPane.showMessageDialog(frame,
                    "Clear the board before placing a new piece.",
                    "Board Not Empty", JOptionPane.ERROR_MESSAGE);
                return;
            }
            //flip because top row in chess board is 8 and for index bounds
            int row = 8 - Integer.parseInt((String) rowSelector.getSelectedItem());
            //because it is letters, so get index that is the equal in num
            int col = colSelector.getSelectedIndex();
            String selectedColor = (String)colorSelector.getSelectedItem();
            String selectedPiece = (String) pieceSelector.getSelectedItem();




            // Check if place is taken
            // if (boardCellArray[row][col].getComponentCount() > 0) {
            //     JOptionPane.showMessageDialog(frame, "Place is not empty");
            //     return;
            // }

            //check if selected piece is inside the set
            if(usedPieces.contains(selectedPiece)){
                //
                JOptionPane.showMessageDialog(frame,
                    selectedPiece + " has already been used. Please pick a different piece.",
                    "Invalid Piece", JOptionPane.ERROR_MESSAGE);
                return;
            //check piece type, color, and place    
            }else{
                usedPieces.add(selectedPiece);
                //creating with figure attributes for activePiece
                ChessColor color = ChessColor.valueOf(selectedColor.toUpperCase());
                LocationX column = LocationX.valueOf((String) colSelector.getSelectedItem());
                int chessRow = Integer.parseInt((String) rowSelector.getSelectedItem());
            //    activePiece = getSelectedItem();
                switch (selectedPiece){
                    case("Pawn"):
                        activePiece = new Pawn(color, chessRow, column);
                        if (selectedColor.equals("white")){
                            placeImage(boardCellArray, row, col, "chess/chesspieces/wp.png");
                        }else{
                            placeImage(boardCellArray, row, col, "chess/chesspieces/bp.png");
                        }
                        break;
                    case("Knight"):
                        activePiece = new Knight(color, chessRow, column);
                        if (selectedColor.equals("white")){
                            placeImage(boardCellArray, row, col, "chess/chesspieces/wn.png");
                        }else{
                            placeImage(boardCellArray, row, col, "chess/chesspieces/bn.png");
                        }
                        break;
                    case("King"):
                        activePiece = new King(color, chessRow, column);
                        if (selectedColor.equals("white")){
                            placeImage(boardCellArray, row, col, "chess/chesspieces/wk.png");
                        }else{
                            placeImage(boardCellArray, row, col, "chess/chesspieces/bk.png");
                        }
                        break;
                    case("Bishop"):
                        activePiece = new Bishop(color, chessRow, column);
                        if (selectedColor.equals("white")){
                            placeImage(boardCellArray, row, col, "chess/chesspieces/wb.png");
                        }else{
                            placeImage(boardCellArray, row, col, "chess/chesspieces/bb.png");
                        }
                        break;
                    case("Queen"):
                        activePiece = new Queen(color, chessRow, column);
                        if (selectedColor.equals("white")){
                            placeImage(boardCellArray, row, col, "chess/chesspieces/wq.png");
                        }else{
                            placeImage(boardCellArray, row, col, "chess/chesspieces/bq.png");
                        }
                        break;
                    case("Rook"):
                        activePiece = new Rook(color, chessRow, column);
                        if (selectedColor.equals("white")){
                            placeImage(boardCellArray, row, col, "chess/chesspieces/wr.png");
                        }else{
                            placeImage(boardCellArray, row, col, "chess/chesspieces/br.png");
                        }
                        break;
                    default:
                        break;
                }
            }

           //confirmation of placing piece

           //turn column to character for print
           char colLetter = (char) ('a' + col);
            String [] options = {"Continue", "Undo"}; // Custom labels
            int choice = JOptionPane.showOptionDialog(
                frame, // parent component
                "Placed " + selectedPiece + " at " + (8-row) + ", " + colLetter, // Message
                "Confirm Move", // title of box
                JOptionPane.YES_NO_OPTION, // type of option set
                JOptionPane.QUESTION_MESSAGE, // Type of message (info, warning, etc.)
                null, // custom icon
                options, // array of button labels
                options[0] // default selected option.
            );

            switch (choice) {
                case 0:
                    return;
                case 1:
                    activePiece = null;
                    boardCellArray[row][col].removeAll();
                    boardCellArray[row][col].revalidate();
                    boardCellArray[row][col].repaint();                    
                    usedPieces.remove(selectedPiece);
                default: //in case of pressing escape or closing dialog, treat as "Undo"
                    activePiece = null;
                    boardCellArray[row][col].removeAll();
                    boardCellArray[row][col].revalidate();
                    boardCellArray[row][col].repaint();                    
                    usedPieces.remove(selectedPiece);
            }
        });

        moveButton.addActionListener(e ->{
            //check that a piece was placed
            if (activePiece == null){
                JOptionPane.showMessageDialog(frame,
                    "Please place a piece before attempting to move.",
                    "Invalid Move", JOptionPane.ERROR_MESSAGE);
                return;
            }
            

            try{
                
                //flip because top row in chess board is 8 and for index bounds

                //row - for pieceType - for board
                int newRow = Integer.parseInt((String) targetRowSelector.getSelectedItem());
                int targetRow = 8 - newRow;   
                
                //color - for board - for piecetype


                //column - for pieceType - for board
                LocationX newColumn = LocationX.valueOf((String) targetColSelector.getSelectedItem());
                int targetCol = targetColSelector.getSelectedIndex();
                
                //get the old position
                int row = 8 - activePiece.row;
                int col = activePiece.column.ordinal();

                //make move
                boolean move = activePiece.moveTo(newColumn, newRow);

                if(move){
                    boardCellArray[row][col].removeAll();
                    boardCellArray[row][col].revalidate();
                    boardCellArray[row][col].repaint();
                
                    switch (activePiece.pieceType){
                        case PAWN:
                            if (activePiece.color == ChessColor.WHITE){
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/wp.png");
                            }else{
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/bp.png");
                            }
                            break;
                        case KNIGHT:       
                            if (activePiece.color == ChessColor.WHITE){
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/wn.png");
                            }else{
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/bn.png");
                            }
                            break;
                        case KING:
                            
                            if (activePiece.color == ChessColor.WHITE){
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/wk.png");
                            }else{
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/bk.png");
                            }
                            break;
                        case BISHOP:
                            if (activePiece.color == ChessColor.WHITE){
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/wb.png");
                            }else{
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/bb.png");
                            }
                            break;
                        case QUEEN:
                            if (activePiece.color == ChessColor.WHITE){
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/wq.png");
                            }else{
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/bq.png");
                            }
                            break;
                        case ROOK:
                            if (activePiece.color == ChessColor.WHITE){
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/wr.png");
                            }else{
                                placeImage(boardCellArray, targetRow, targetCol, "chess/chesspieces/br.png");
                            }
                            break;
                        default:
                            break;
                    }

                    JOptionPane.showMessageDialog(frame, "Move successful!");
                }    
            }catch (InvalidMoveException a) {
                JOptionPane.showMessageDialog(frame,
                    a.getMessage(),
                    "Invalid Move", JOptionPane.ERROR_MESSAGE);
                return;
            }   
        });

        //clear button action
        clearButton.addActionListener(e -> {
            activePiece = null;
            usedPieces.clear();
            for(int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    boardCellArray[row][col].removeAll();
                    boardCellArray[row][col].revalidate();
                    boardCellArray[row][col].repaint();
                }
            }
            JOptionPane.showMessageDialog(frame, "Board Cleared!");
        });

        exitButton.addActionListener(e -> {
            System.exit(0);
        });

        frame.setVisible(true);
    }

    private static void placeImage(JPanel[][] boardCellArray, int row, int col, String imagePath) {
        boardCellArray[row][col].removeAll(); // Clear previous content

        // Ensure leading slash for classpath lookup from package root
        String resourcePath = imagePath.startsWith("/") ? imagePath : "/" + imagePath;
        java.net.URL imgURL = chessGUI.class.getResource(resourcePath);
        if (imgURL == null) {
            JOptionPane.showMessageDialog(null,
                "Could not find icon: " + resourcePath,
                "Image Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ImageIcon icon = new ImageIcon(imgURL);
        Image scaledImage = icon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel pieceLabel = new JLabel(scaledIcon);
        boardCellArray[row][col].add(pieceLabel);
        boardCellArray[row][col].revalidate();
        boardCellArray[row][col].repaint();
    }
}