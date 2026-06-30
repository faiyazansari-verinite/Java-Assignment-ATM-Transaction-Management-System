import java.util.HashMap;
import java.util.Scanner;

public interface AccountOperations {
    BankAccount deposit(String accountNumberInput, String amountInput);
    void createBankAccount(String customerName, String accountNumberInput);
    BankAccount withdraw(String accountNumberInput, String amountInput);
    BankAccount searchBankAccount(String accountNumberInput);
    BankAccount checkAccountBalance(String accountNumberInput);
    HashMap<Integer, BankAccount> showAllAccounts();
}
