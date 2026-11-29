package chess;
/** Exception class for invalid piece input
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public class InvalidPieceException extends Exception{

    /** Name of the piece provided by the user */
    private String pieceName;
    /** Reason for exception */
    private String reason;

    /** Creates an exception with the piece name and reason
     * @author Edwin Gonzalez, Osmar Leon
     * @param pieceName Name of the piece input
     * @param reason Reason for exception
     */
    public InvalidPieceException(String pieceName, String reason){
        this.pieceName = pieceName;
        this.reason = reason;
    }

    /** Returns a custom message showing invalid piece name along with reason
     * @author Edwin Gonzalez, Osmar Leon
     * @return a text description of the error
     */
    @Override
    public String getMessage(){
        return "Invalid piece \"" + pieceName + "\": " + reason + ".";
    }

    /** Returns the name of the piece input given by the user
     * @author Edwin Gonzalez, Osmar Leon
     * @return the name of the piece input
     */
    public String getPieceName(){
        return pieceName;
    }
}