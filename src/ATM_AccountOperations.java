import Custom_Exceptions.*;

import java.util.HashMap;
import java.util.Scanner;

public class ATM_AccountOperations implements AccountOperations{
    private HashMap<Integer, BankAccount> accounts = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void createBankAccount() {
        System.out.print("Enter Customer Name : ");
        String customerName = scanner.nextLine().trim();

        if (customerName.isEmpty()){
            throw new InvalidCustomerNameException("Customer name cannot be empty");
        }

        if (!customerName.matches("[a-zA-Z ]+")){ //can contain lowercase, uppercase and spaces only
            throw new InvalidCustomerNameException("Customer name can only contain alphabets and spaces");
        }

        System.out.print("Enter Account Number : ");
        String accountNumberInput = scanner.nextLine().trim();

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
        System.out.println("\nACCOUNT CREATED SUCCESSFULLY WITH THE FOLLOWING CREDENTIALS : " + "\n"+ newAccount);
    }

    @Override
    public void deposit(){
        System.out.print("Enter Account number : ");
        String accountNumberInput = scanner.nextLine().trim();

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

        System.out.print("Enter the amount to be deposited : ");
        String amountInput = scanner.nextLine().trim();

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
        double previousBalance = account.getAccountBalance();
        account.deposit(amount);
        double updatedBalance = account.getAccountBalance();

        System.out.println(
        "\nAMOUNT "+amount+" DEPOSITED SUCCESSFULLY to ACCOUNT NUMBER -> "+accountNumber+
        "\nPrevious Balance -> "+previousBalance+" || Updated Balance -> "+updatedBalance);
    }

    @Override
    public void withdraw() {

    System.out.print("Enter Account Number : ");
    String accountNumberInput = scanner.nextLine().trim();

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

    System.out.print("Enter the amount to be withdrawn : ");
    String amountInput = scanner.nextLine().trim();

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

    double updatedBalance = account.getAccountBalance();

    System.out.println(
            "\nAMOUNT " + amount + " WITHDRAWN SUCCESSFULLY FROM ACCOUNT NUMBER -> " + accountNumber +
            "\nPrevious Balance -> " + previousBalance +
            " || Updated Balance -> " + updatedBalance);
}

    @Override
    public void searchBankAccount() {

        System.out.print("Enter Account Number : ");
        String accountNumberInput = scanner.nextLine().trim();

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

        System.out.println("\nACCOUNT DETAILS FOUND WITH THE FOLLOWING CREDENTIALS:\n" + account);
    }

    @Override
    public void checkAccountBalance() {

        System.out.print("Enter Account Number : ");
        String accountNumberInput = scanner.nextLine().trim();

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

        double accountBalance = account.getAccountBalance();

        System.out.println("AVAILABLE BALANCE IN ACCOUNT NUMBER " + accountNumber + " is -> " + accountBalance);
    }

    @Override
    public void showAllAccounts(){

        if (accounts.isEmpty()) {
            throw new NoAccountsFoundException("No bank accounts found.");
        }

        for(BankAccount account : accounts.values()) {
            System.out.println(account);
            System.out.println("                     ------*------*------*------*------");
        }
    }
}
