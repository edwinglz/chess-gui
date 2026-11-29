package chess;

/** class King inherits class Queen
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public class King extends Queen{
    //constructors


    /** Creates object King with its color and position, inheriting from parent class Queen
     * @author Edwin Gonzalez, Osmar Leon
     * @param color color of piece 
     * @param row current row
     * @param column current column
     */
    public King(ChessColor color,int row,LocationX column) {
        super(PieceType.KING,color,row,column);
    }

    //METHODS

    /**
     * A king has the same movement as the Queen, but limited to a distance of one square
     * @author Edwin Gonzalez, Osmar Leon
     * @param column the target column (a-h)
     * @param row the target row (1-8)
     * @return true if the conditions are valid
     */
    @Override
    public boolean moveTo(LocationX column, int row) throws InvalidMoveException{
        int colDiff = Math.abs(this.column.ordinal() - column.ordinal());
        int rowDiff = Math.abs(this.row - row);
        // A King cannot move more than 1 square away in either direction
        if (colDiff > 1 || rowDiff > 1) {
            throw new InvalidMoveException(pieceType,column,row);
        }
        // If movement is one square in any direction, then if 
        // it is also a valid Queen move, it is also a valid King move
        // *is this a greek philosophy type thought? lol
        return super.moveTo(column,row);
    }
}