package chess;
/** class Bishop provides implementation for IntFigure
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
*/
public class Bishop extends Figure{


    //constructors

    /** Creates a Bishop object with its color and position
     * @author Edwin Gonzalez, Osmar Leon
     * @param color color of the piece
     * @param row current row
     * @param column current column
     */
    public Bishop(ChessColor color,int row,LocationX column) {
        super(PieceType.BISHOP, color, row, column);
    }

    //methods

    /** {@inheritDoc}
     * A bishop can only move diagonally
     * 
     * @author Edwin Gonzalez, Osmar Leon
     * @param column the target column (a-h)
     * @param row the target row (1-8)
     * @return true if move is valid
     */
    @Override 
    public boolean moveTo(LocationX column, int row) throws InvalidMoveException  {
        
        int currentCol = this.column.ordinal();
        //if position stays the same
        if(column.ordinal() == currentCol && row == this.row){
            throw new InvalidMoveException(pieceType, column, row);
        }
        //can only move diagonally
        boolean isBishopMove = Math.abs(column.ordinal() - currentCol) == Math.abs(row - this.row);
        if (!isBishopMove){
            throw new InvalidMoveException(pieceType, column, row);
        }
        this.column = column;
        this.row = row;
        return true;
    }

    /** Returns a string showing the piece, its color, and position
     * 
     * @author Edwin Gonzalez, Osmar Leon
     * @return a text description of the piece
     */
    @Override
    public String toString(){
        return color + " " + pieceType + " at " + column + row;
    }
}