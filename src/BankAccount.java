public class BankAccount {
    private int AccountNumber;
    private String CustomerName;
    private double AccountBalance;

    public BankAccount(String CustomerName, int AccountNumber){
        this.AccountNumber = AccountNumber;
        this.CustomerName = CustomerName;
        this.AccountBalance = 0.0;
    }

    public synchronized void deposit(double amount){
        this.AccountBalance += amount;
    }
    public synchronized void withdraw(double amount){
        this.AccountBalance -= amount;
    }
    public int getAccountNumber(){
        return AccountNumber;
    }

    public String getCustomerName(){
        return CustomerName;
    }

    public synchronized double getAccountBalance(){
        return AccountBalance;
    }

    @Override
    public String toString() {
        return "Account Number: " + AccountNumber +
                " || "+"Customer Name: " + CustomerName +
                " || "+"Account Balance: " + AccountBalance;
    }
}
