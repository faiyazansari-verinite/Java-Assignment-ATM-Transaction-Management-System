package Custom_Exceptions;

public class InvalidAmountException extends ATMException{

    public InvalidAmountException(String message){
        super(message);
    }
}
