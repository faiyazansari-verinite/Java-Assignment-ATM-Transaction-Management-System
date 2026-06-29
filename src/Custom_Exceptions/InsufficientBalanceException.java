package Custom_Exceptions;

public class InsufficientBalanceException extends ATMException{
    public InsufficientBalanceException(String message){
        super(message);
    }
}
