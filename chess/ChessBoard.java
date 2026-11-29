package chess;
/**Chessboard class implements IntChessBoard and the method verifyCoordinate
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public class ChessBoard implements IntChessBoard{

    // locationx is checked much earlier

    /**
     * {@inheritDoc}
     * @author Edwin Gonzalez, Osmar Leon
     * @param column the target column (a-h)
     * @param row the target row (1-8)
     * @return true if coordinates are within range
     */
    @Override
    public boolean verifyCoordinate(LocationX column, int row) throws OutOfRangeException{
        if(row < MIN_ROW || row > MAX_ROW){
            throw new OutOfRangeException(row);
        }
        return true;
    }
}