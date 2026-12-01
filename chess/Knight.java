package chess;

/** class Knight inherits and provides implementation for Figure
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public class Knight extends Figure{
    
    //constructors

    /** Creates object Knight with its color and position, inheriting from parent class Figure
     * @author Edwin Gonzalez, Osmar Leon
     * @param color color of piece 
     * @param row current row
     * @param column current column
     */
    public Knight(ChessColor color,int row,LocationX column){
        super(PieceType.KNIGHT, color, row, column);
    }

    

    //methods

    /** {@inheritDoc}
     * 
     * @author Edwin Gonzalez, Osmar Leon
     * @return a text description of the piece
     */
    @Override
    public String toString(){
        return super.toString();
    }

    /**{@inheritDoc}
     * A knight can only move in an L shape
     * @author Edwin Gonzalez, Osmar Leon
     * @param column the target column (a-h)
     * @param row the target row (1-8)
     * @return true if movement is valid
     */
    @Override 
    public boolean moveTo(LocationX column, int row) throws InvalidMoveException{
        int currentCol = this.column.ordinal();
    
        //validation
        if((Math.abs(currentCol - column.ordinal()) == 1 && Math.abs(this.row - row) == 2) || (Math.abs(this.row - row) == 1 && Math.abs(currentCol -
        column.ordinal()) == 2)){
            this.column = column;
            this.row = row;
            return true;
        }
        throw new InvalidMoveException(pieceType, column, row);

    }
}