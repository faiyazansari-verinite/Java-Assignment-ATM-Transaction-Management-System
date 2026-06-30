import Custom_Exceptions.*;

import java.util.HashMap;
import java.util.Scanner;

public class ATM_AccountOperations implements AccountOperations{
    private HashMap<Integer, BankAccount> accounts = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void createBankAccount(String customerName, String accountNumberInput) {

        if (customerName.isEmpty()){
            throw new InvalidCustomerNameException("Customer name cannot be empty");
        }

        if (!customerName.matches("[a-zA-Z ]+")){ //can contain lowercase, uppercase and spaces only
            throw new InvalidCustomerNameException("Customer name can only contain alphabets and spaces");
        }

        if (accountNumberInput.isEmpty()){
            throw new InvalidAccountNumberException("Account number cannot be empty");
        }

        if (!accountNumberInput.matches("\\d+")){
            throw new InvalidAccountNumberException("Account number must only contains digits from 0 to 9");
        }

        int accountNumber = Integer.parseInt(accountNumberInput);

        if (accounts.containsKey(accountNumber)){
            throw new AccountAlreadyExistsException("Account already exists with the given account number.");
        }

        BankAccount newAccount = new BankAccount(customerName, accountNumber);
        accounts.put(accountNumber, newAccount);
        System.out.println("ACCOUNT CREATED SUCCESSFULLY WITH THE FOLLOWING CREDENTIALS : " + "\n"+ newAccount);
    }

    @Override
    public BankAccount deposit(String accountNumberInput, String amountInput){

        if (!accountNumberInput.matches("\\d+")){
            throw new InvalidAccountNumberException("Account number must only contains digits from 0 to 9");
        }

        if (accountNumberInput.isEmpty()){
            throw new InvalidAccountNumberException("Account number cannot be empty.");
        }

        int accountNumber = Integer.parseInt(accountNumberInput);

        if(!accounts.containsKey(accountNumber)){
            throw new AccountNotFoundException("Account does not exist");
        }

        if(amountInput.isEmpty()){
            throw new InvalidAmountException("Deposit amount cannot be empty.");
        }

        if (!amountInput.matches("\\d+(\\.\\d+)?")){ // taking optional(?) decimal as input
            throw new InvalidAmountException("Deposit amount must be a valid positive number.");
        }

        double amount = Double.parseDouble(amountInput);

        if (amount<=0){
            throw new InvalidAmountException("Deposit amount must be greater than 0");
        }

        BankAccount account = accounts.get(accountNumber);
        account.deposit(amount);
        return account;
    }

    @Override
    public BankAccount withdraw(String accountNumberInput, String amountInput) {

    if (accountNumberInput.isEmpty()) {
        throw new InvalidAccountNumberException("Account number cannot be empty.");
    }

    if (!accountNumberInput.matches("\\d+")) {
        throw new InvalidAccountNumberException("Account number must only contain digits from 0 to 9.");
    }

    int accountNumber = Integer.parseInt(accountNumberInput);

    if (!accounts.containsKey(accountNumber)) {
        throw new AccountNotFoundException("Account does not exist.");
    }

    if (amountInput.isEmpty()) {
        throw new InvalidAmountException("Withdrawal amount cannot be empty.");
    }

    if (!amountInput.matches("\\d+(\\.\\d+)?")) {
        throw new InvalidAmountException("Withdrawal amount must be a valid positive number.");
    }

    double amount = Double.parseDouble(amountInput);

    if (amount <= 0) {
        throw new InvalidAmountException("Withdrawal amount must be greater than 0.");
    }

    BankAccount account = accounts.get(accountNumber);

    double previousBalance = account.getAccountBalance();

    if (previousBalance < amount) {
        throw new InsufficientBalanceException("Insufficient balance. Available balance is " + previousBalance);
    }

    account.withdraw(amount);

    return account;
}

    @Override
    public BankAccount searchBankAccount(String accountNumberInput) {

        if (accountNumberInput.isEmpty()) {
            throw new InvalidAccountNumberException("Account number cannot be empty.");
        }

        if (!accountNumberInput.matches("\\d+")) {
            throw new InvalidAccountNumberException("Account number must only contain digits from 0 to 9.");
        }

        int accountNumber = Integer.parseInt(accountNumberInput);

        if (!accounts.containsKey(accountNumber)) {
            throw new AccountNotFoundException("Account does not exist.");
        }

        BankAccount account = accounts.get(accountNumber);
        return account;
    }

    @Override
    public BankAccount checkAccountBalance(String accountNumberInput) {

        if (accountNumberInput.isEmpty()) {
            throw new InvalidAccountNumberException("Account number cannot be empty.");
        }

        if (!accountNumberInput.matches("\\d+")) {
            throw new InvalidAccountNumberException("Account number must only contain digits from 0 to 9.");
        }

        int accountNumber = Integer.parseInt(accountNumberInput);

        if (!accounts.containsKey(accountNumber)) {
            throw new AccountNotFoundException("Account does not exist.");
        }

        BankAccount account = accounts.get(accountNumber);
        return account;
    }

    @Override
    public HashMap<Integer, BankAccount> showAllAccounts(){

        if (accounts.isEmpty()) {
            throw new NoAccountsFoundException("No bank accounts found.");
        }
        return accounts;
    }
}