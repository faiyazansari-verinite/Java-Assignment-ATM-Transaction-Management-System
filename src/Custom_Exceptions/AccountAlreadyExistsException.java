package Custom_Exceptions;

public class AccountAlreadyExistsException extends ATMException{
    public AccountAlreadyExistsException(String message) {
        super(message);
    }
}
