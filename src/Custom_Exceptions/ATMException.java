package Custom_Exceptions;

public class ATMException extends RuntimeException{
    public ATMException(String message){
        super(message);
    }
}
