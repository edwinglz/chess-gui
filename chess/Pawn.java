package chess;
/** class Pawn inherits and provides implementation for Figure
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public class Pawn extends Figure{
    //constructors

    /** Creates object Pawn with its color and position, inheriting from parent class Figure
     * @author Edwin Gonzalez, Osmar Leon
     * @param color color of piece 
     * @param row current row
     * @param column current column
     */
    public Pawn(ChessColor color,int row,LocationX column){
        super(PieceType.PAWN, color, row, column);
    }

    //methods

    /** {@inheritDoc}
     * @author Edwin Gonzalez, Osmar Leon
     * @return a text description of the piece
     */
    @Override 
    public String toString(){
        return super.toString();
    }


    /** {@inheritDoc}
     * A pawn can only move once up (or twice if starting from row 2) 
     * if its color is white, and once down (or twice if starting from row 7) if its color is black
     * @author Edwin Gonzalez, Osmar Leon
     * @param column the target column (a-h)
     * @param row the target row (1-8)
     * @return true if all conditions are valid
     */
    @Override 
    public boolean moveTo(LocationX column, int row) throws InvalidMoveException{
        int currentCol = this.column.ordinal();
        // A pawn can never change columns if there are no other pieces to capture
        if (column.ordinal() != currentCol) {
            throw new InvalidMoveException(pieceType, column, row);
        }
        // White moves UP (+1 row, or +2 rows from starting row 2)
        if (color == ChessColor.WHITE) {
            if (row == this.row + 1) {
                this.column = column;
                this.row = row;
                return true;
            }
            // Optional: standard chess allows 2 squares forward from row 2
            if (this.row == 2 && row == this.row + 2) {
                this.column = column;
                this.row = row;
                return true;
            }
        }
        // Black moves DOWN (-1 row, or -2 rows from starting row 7)
        else if (color == ChessColor.BLACK) {
            if (row == this.row - 1) {
                this.column = column;
                this.row = row;
                return true;
            }
            // Optional: standard chess allows 2 squares forward from row 7
            if (this.row == 7 && row == this.row - 2) {
                this.column = column;
                this.row = row;
                return true;
            }
        }
        throw new InvalidMoveException(pieceType, column, row);
    }
}