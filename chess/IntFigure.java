package chess;


/** Interface that serves as the blueprint for Chess Pieces to use moveTo method
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public interface IntFigure{

    /** method moveTo sets the coordinate to which the user wants the piece to move
     * @author Edwin Gonzalez, Osmar Leon
     * @param column is set as an object of enum class LocationX from a-h
     * @param row is an integer from 1-8
     * @throws InvalidMoveException if move is invalid
     * @return a boolean value
     */
    boolean moveTo(LocationX column, int row) throws InvalidMoveException;
}