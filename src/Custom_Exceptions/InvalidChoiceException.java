package Custom_Exceptions;

public class InvalidChoiceException extends ATMException{
    public InvalidChoiceException(String message){
        super(message);
    }
}
