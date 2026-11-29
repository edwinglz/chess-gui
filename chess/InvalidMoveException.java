package chess;
/** Exception class for an invalid move
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public class InvalidMoveException extends Exception{

    /** Type of chess piece */
    private PieceType pieceType;

    /** Target row value  */
    private int rowValue;

    /** Target column value  */
    private LocationX columnValue;

    /** Creates an exception with the piece type and its position
     * @author Edwin Gonzalez, Osmar Leon
     * @param pieceType type of chess piece
     * @param columnValue target column value
     * @param rowValue target row value
     */
    public InvalidMoveException(PieceType pieceType,LocationX columnValue, int rowValue){
        this.pieceType = pieceType;
        this.columnValue = columnValue;
        this.rowValue = rowValue;
    }

    /** Returns a custom message showing the piece and the invalid target value
     * @author Edwin Gonzalez, Osmar Leon
     * @return a text description of the error
     */

    @Override
    public String getMessage(){
        return pieceType + " cannot move to " + columnValue + rowValue;
    }
}