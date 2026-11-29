package chess;

/** Interface that serves as the blueprint for the ChessBoard class to use verifyCoordinate method
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public interface IntChessBoard{

    /**Verifies the coordinate given by the user is within range
     * @author Edwin Gonzalez, Osmar Leon
     * @param column is set as an object of enum class LocationX from a-h
     * @param row is an integer from 1-8 
     * @return a boolean value
     * @throws OutOfRangeException if the row is outside the range 1-8
     * */
    public boolean verifyCoordinate(LocationX column, int row) throws OutOfRangeException;

    //static ints for verifying purposes

    /** Final minimum value of a row */
    public static final int MIN_ROW = 1;
    /** Final maximum value of a row */
    public static final int MAX_ROW = 8;
}