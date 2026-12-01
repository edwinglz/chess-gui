// package chess;
// import java.util.Scanner;

//--------------------------------------------------------------------------------------------------------------------------------------------
//--------------------------------------------------------------------------------------------------------------------------------------------
//--------------------------------------------------------------------------------------------------------------------------------------------
//  Lab Six - GUI, collections, and Unit Testing 
//  by: Edwin Gonzalez and Osmar Leon
//
// 
//
//--------------------------------------------------------------------------------------------------------------------------------------------
// Change Log:
// 11/29 - added GUI class from Tic-Tac-Toe in-class assignment.
// Reusing the Lab4 project for chess GUI functionality.
//--------------------------------------------------------------------------------------------------------------------------------------------
//--------------------------------------------------------------------------------------------------------------------------------------------
//--------------------------------------------------------------------------------------------------------------------------------------------


// /** lab4 class provides user implementation for the Chess Lab
//  * @author Edwin Gonzalez, Osmar Leon
//  * @version 4.0
//  *@since 10-19-26
//  */
// public class lab4{



//     //custom method to keep asking until the piece type name is correct

//     /**getPieceType repeatedly shows the user available piece types until conditions are met
//      * @author Edwin Gonzalez, Osmar Leon
//      * @param scanner Scanner for requesting inputs
//      * @param piecesArray Array for containing user-input pieces
//      * @return the valid piece type given by the user
//      */
//     public static PieceType getPieceType(Scanner scanner, Figure[] piecesArray) {
//         while (true) {
//             System.out.print("Piece type (KING, QUEEN, ROOK, KNIGHT, PAWN): ");
//             String input = scanner.nextLine().trim().toUpperCase();

//             try {
//                 return checkPieceType(input, piecesArray);
//             } catch (InvalidPieceException e) {
//                 System.out.println(e.getMessage() + "\n");
//                 // back to the prompt
//             }
//         }
//     }

//     //custom method to check the piece name, throws our custom exception if it can't be used

//     /**checkPieceType checks if name input of piece is within the allowed pieces, excluding Bishop
//      * @author Edwin Gonzalez, Osmar Leon
//      * @param input user input (name of piece)
//      * @param piecesArray Array for containing user-input pieces
//      * @throws InvalidPieceException if the name is not a valid piece, is the Bishop, or was already used
//      * @return returns piece if all conditions are met
//      */
//     public static PieceType checkPieceType(String input, Figure[] piecesArray) throws InvalidPieceException {

//         // check if name is real piece type
//         PieceType type;
//         try {
//             type = PieceType.valueOf(input);
//         } catch (IllegalArgumentException e) {
//             throw new InvalidPieceException(input, "it is not one of the listed pieces");
//         }

//         // Bishop does not extend Figure, so it can't go in the array
//         if (type == PieceType.BISHOP) {
//             throw new InvalidPieceException(input, "the Bishop can't be stored in the array, you will create it separately at the end");
//         }

//         // check if name of piece has been used already
//         for (int i = 0; i < piecesArray.length; i++) {

//             //if null that means no more pieces
//             if (piecesArray[i] == null) {
//                 break;
//             }
//             if (piecesArray[i].pieceType == type) {
//                 throw new InvalidPieceException(input, "that piece has already been used, please pick a new one");
//             }
//         }

//         //passed all checks
//         return type;
//     }

//     /**ChessColor asks user for piece color input until input is valid
//      * @author Edwin Gonzalez, Osmar Leon
//      * @param scanner Scanner for requesting inputs
//      * @return the color the user chose
//      */
//     //custom method to keep asking until the color is valid
//     public static ChessColor getColor(Scanner scanner) {
//         while (true) {
//             System.out.print("Color (white or black): ");
//             String input = scanner.nextLine().trim().toUpperCase();

//             try {
//                 return ChessColor.valueOf(input);
//             } catch (IllegalArgumentException e) {
//                 System.out.println("Invalid color. Please try again.");
//             }
//         }
//     }

//     //custom method to keep asking until the position is on the board, returns it as a String like "e4"

//     /**getPosition asks user for position (e.g. e4) until the input is valid (within bounds)
//      * @author Edwin Gonzalez, Osmar Leon
//      * @param scanner Scanner for requesting inputs
//      * @param chessboard chessboard object for checking bounds
//      * @param prompt prompt containing instructions for user
//      * @return the position given by the user
//      */
//     public static String getPosition(Scanner scanner, ChessBoard chessboard, String prompt) {
//         while (true) {
//             System.out.println(prompt);
//             String position = scanner.nextLine().trim().toLowerCase();

//             // Check basic length and types before getting column and row
//             if (position.length() != 2
//                 || !Character.isLetter(position.charAt(0))
//                 || !Character.isDigit(position.charAt(1))) {
//                 System.out.println("Invalid position! Type a letter followed by a number (e.g., e4).");
//                 continue;
//             }

//             // Check if on the board
//             try {
//                 LocationX column = getColumn(position);
//                 int row = getRow(position);
//                 chessboard.verifyCoordinate(column, row);
//                 return position; // Valid input, exit loop
//             } catch (IllegalArgumentException e) {
//                 // valueOf throws this when the letter is not a..h
//                 System.out.println("Column value must be a letter from a to h. You provided " + position.charAt(0) +".");
//             } catch (OutOfRangeException e) {
//                 System.out.println(e.getMessage());
//             }
//         }
//     }

//     //turns the letter of a position like "e4" into the LocationX enum

//     /**getColumn gets the column value of the user input position
//      * @author Edwin Gonzalez, Osmar Leon
//      * @param position string position input (e.g. e4)
//      * @return the enum value of the column (first character)
//      */
//     public static LocationX getColumn(String position) {
//         return LocationX.valueOf(position.substring(0, 1));
//     }

//     //turns the number of a position like "e4" into the row

//     /**getRow gets the row value of the user input position
//      * @author Edwin Gonzalez, Osmar Leon
//      * @param position string position input (e.g. e4)
//      * @return the int value of the row (second character)
//      */
//     public static int getRow(String position) {
//         return Character.getNumericValue(position.charAt(1));
//     }

//     //MAIN

//     /**main method acts as the main service for user implementation, providing instructions, descriptions, and calling methods
//      * @author Edwin Gonzalez, Osmar Leon
//      *@param args command-line arguments
//       */
//     public static void main(String[] args){
//         ChessBoard chessboard = new ChessBoard();
//         Scanner scanner = new Scanner(System.in);

//         // Bishop doesn't extend Figure, so the array only holds the other five pieces
//         Figure[] pieces = new Figure[5];
//         System.out.println("Welcome! The program will ask for details to create five chess pieces, and then a Bishop. Please enter the details as prompted.");

//         //for loop to get user input for each piece and create the corresponding chess piece in the array
//         for(int i = 0; i < pieces.length; i++){
//             System.out.println("\nEnter details for piece " + (i + 1) + ":");

//             //Get Piece Type
//             PieceType pieceType = getPieceType(scanner, pieces);
//             //Get Color
//             ChessColor color = getColor(scanner);
//             //Get Row and Column
//             String startingPosition = getPosition(scanner, chessboard,
//                 "Please type the starting position of your piece (e.g., e4)(a..h)(1..8): ");
//             LocationX column = getColumn(startingPosition);
//             int row = getRow(startingPosition);

//             switch(pieceType){
//                 case KING:
//                     pieces[i] = new King(color, row, column);
//                     break;
//                 case QUEEN:
//                     pieces[i] = new Queen(color, row, column);
//                     break;
//                 case ROOK:
//                     pieces[i] = new Rook(color, row, column);
//                     break;
//                 case KNIGHT:
//                     pieces[i] = new Knight(color, row, column);
//                     break;
//                 case PAWN:
//                     pieces[i] = new Pawn(color, row, column);
//                     break;
//                 default:
//                     // BISHOP is rejected in checkPieceType, so it never gets here
//                     break;
//             }
//         }
//         //end of for loop

//         //Bishop is created on its own since it can't go in the Figure array
//         System.out.println("\nEnter details for the Bishop:");
//         ChessColor bishopColor = getColor(scanner);
//         String bishopPosition = getPosition(scanner, chessboard,
//             "Please type the starting position of your Bishop (e.g., e4)(a..h)(1..8): ");
//         Bishop bishop = new Bishop(bishopColor, getRow(bishopPosition), getColumn(bishopPosition));

//         //Get target coordinates
//         String targetPosition = getPosition(scanner, chessboard,
//             "\nPlease type the target position of your pieces (e.g., e4)(a..h)(1..8): ");
//         LocationX targetColumn = getColumn(targetPosition);
//         int targetRow = getRow(targetPosition);

//         System.out.println("\nResults:");

//         //traverse array and check if it is a valid move
//         for (int i = 0; i < pieces.length; i++) {
//             try {
//                 pieces[i].moveTo(targetColumn, targetRow);
//                 System.out.println(pieces[i] + " can move to " + targetPosition);
//             } catch (InvalidMoveException e) {
//                 System.out.println(pieces[i] + " -> " + e.getMessage());
//             }
//         }

       

//         scanner.close();
//     }
// }