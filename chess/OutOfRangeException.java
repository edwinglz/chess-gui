package chess;
/** Exception class for out of range coordinates
 * @author Edwin Gonzalez, Osmar Leon
 * @version 4.0
 * @since 10-19-26
 */
public class OutOfRangeException extends Exception{

    /** The target row value provided by the user */
    private int rowValue;

    /** Creates an exception with the target row value
     * @author Edwin Gonzalez, Osmar Leon
     * @param rowValue the target row value
     */
    public OutOfRangeException(int rowValue){
        this.rowValue = rowValue;
    }

    /** Returns custom message showing the invalid row value input
     * @author Edwin Gonzalez, Osmar Leon
     * @return a text description of the error
     */
    @Override
    public String getMessage(){
        return "Row value must be in the range 1-8. You provided " + rowValue +".";
    }
    

}