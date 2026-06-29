package Custom_Exceptions;

public class NoAccountsFoundException extends ATMException {

    public NoAccountsFoundException(String message) {
        super(message);
    }
}
