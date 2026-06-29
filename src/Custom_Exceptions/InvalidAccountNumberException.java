package Custom_Exceptions;

public class InvalidAccountNumberException extends ATMException{

    public InvalidAccountNumberException(String message){
        super(message);
    }
}
