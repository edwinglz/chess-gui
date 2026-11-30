package chess;

/** class Queen inherits class Rook and implements interface IntBishop
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public class Queen extends Rook{
   
    //constructors

    /** Creates object Queen with its color and position, inheriting from parent class Rook
     * @author Edwin Gonzalez, Osmar Leon
     * @param color color of piece 
     * @param row current row
     * @param column current column
     */
    public Queen(ChessColor color,int row,LocationX column) {
        super(PieceType.QUEEN,color,row,column);
    }

    //for king to override

    /** Alternate constructor to allow King to inherit from this class with its own piece type 
     * @author Edwin Gonzalez, Osmar Leon
     * @param pieceType type of piece
     * @param color color of piece
     * @param row current row
     * @param column current column
    */
    protected Queen(PieceType pieceType, ChessColor color,int row,LocationX column){
        super(pieceType, color, row, column);
    }

    //methods


    /** {@inheritDoc}
     * A queen can move under the combined rules of a rook and a bishop, here it inherits 
     * the move condition of rook, and upon failure turns to moveToBishop
     * @author Edwin Gonzalez, Osmar Leon
     * @param column the target column (a-h)
     * @param row the target row (1-8)
     * @return true if Rook movement condition is valid
     */
    @Override
    public boolean moveTo(LocationX column,int row) throws InvalidMoveException{
        //try rook move, if not catch the error and try bishop move
        try{
            super.moveTo(column,row);
            return true;
        }
        catch(InvalidMoveException e){
            return moveToBishop(column,row);
        }   
        
    }

    /** {@inheritDoc}
     * A queen can move under the combined rules of a rook and a bishop, here it turns to the 
     * conditions of a bishop's movement, after failing to satisfy the conditions of a rook
     * @author Edwin Gonzalez, Osmar Leon
     * @param column the target column (a-h)
     * @param row the target row (1-8)
     * @return true if Bishop movement condition is valid
     */
    
    public boolean moveToBishop(LocationX column, int row) throws InvalidMoveException  {
        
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
    
}