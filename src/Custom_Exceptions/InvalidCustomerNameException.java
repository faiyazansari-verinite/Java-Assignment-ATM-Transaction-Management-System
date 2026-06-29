package Custom_Exceptions;

public class InvalidCustomerNameException extends ATMException{
    public InvalidCustomerNameException(String message){
        super(message);
    }
}
