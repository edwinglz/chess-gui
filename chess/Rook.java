package chess;

/** class Rook inherits and provides implementation for Figure
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */

public class Rook extends Figure{
    
    //constructors

    /** Creates object Rook with its color and position, inheriting from parent class Figure
     * @author Edwin Gonzalez, Osmar Leon
     * @param color color of piece 
     * @param row current row
     * @param column current column
     */

    public Rook(ChessColor color,int row,LocationX column){
        super(PieceType.ROOK, color, row, column);
    }
    //for queen to override

    /** Alternate constructor to allow Queen to inherit from this class with its own piece type 
     * @author Edwin Gonzalez, Osmar Leon
     * @param pieceType type of piece
     * @param color color of piece
     * @param row current row
     * @param column current column
    */
    protected Rook(PieceType pieceType, ChessColor color,int row,LocationX column){
        super(pieceType, color, row, column);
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
     * A rook can only move in a straight line (vertically or horizontally)
     * @author Edwin Gonzalez, Osmar Leon
     * @param column the target column (a-h)
     * @param row the target row (1-8)
     * @return true if the condition is valid
     */
    @Override 
    public boolean moveTo(LocationX column, int row) throws InvalidMoveException{
        int currentCol = this.column.ordinal();
        int currentRow = this.row;
        // Rook moves along straight lines: same column OR same row
        boolean sameCol = (currentCol == column.ordinal());
        boolean sameRow = (currentRow == row);
        if ((sameCol && sameRow) || (!sameCol && !sameRow)) {
            throw new InvalidMoveException(pieceType, column, row);
        }
        this.column = column;
        this.row = row;
        return true;
    }
}