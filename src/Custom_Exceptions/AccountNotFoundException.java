package Custom_Exceptions;

public class AccountNotFoundException extends ATMException{
    public AccountNotFoundException(String message){
        super(message);
    }
}
