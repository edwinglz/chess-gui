package chess;
/** Abstract class Figure implements interface IntFigure and serves as the blueprint for each piece excluding the Bishop
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public abstract class Figure implements IntFigure {

    //attributes

    /** The type of piece from the enum class PieceType */
    protected PieceType pieceType;

    /** The color of the piece from the enum class ChessColor. Either BLACK or WHITE */
    protected ChessColor  color;

    /** The current row of the piece, from (1-8) */
    protected int row;

    /** The current column of the piece, from (a-h) */
    protected LocationX column;
   
    //constructors

    /**Creates a new piece at the given position
     * 
     * @author Edwin Gonzalez, Osmar Leon
     * @param pieceType The type (name) of piece
     * @param color The color of the piece
     * @param row The starting row
     * @param column The starting column
     */

    public Figure(PieceType pieceType,ChessColor color,int row,LocationX column){
        this.pieceType = pieceType;
        this.color = color;
        this.row = row;
        this.column = column;
    }

    //methods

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