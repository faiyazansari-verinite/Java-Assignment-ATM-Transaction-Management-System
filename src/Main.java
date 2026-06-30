import Custom_Exceptions.ATMException;
import Custom_Exceptions.InvalidChoiceException;

import java.util.HashMap;
import java.util.Scanner;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

    public static void displayMenu() {
        System.out.println("\n      ATM TRANSACTION SYSTEM - MENU");
        System.out.println("************************************");
        System.out.println("1. Create Bank Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Search Account");
        System.out.println("5. Check Account Balance");
        System.out.println("6. Show All Accounts");
        System.out.println("7. Exit");
        System.out.println("*************************************");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {

        ATM_AccountOperations AtmOperations = new ATM_AccountOperations();
        ExecutorService executor = Executors.newFixedThreadPool(3);
        Scanner scanner = new Scanner(System.in);

        while(1<2){

            try {
                displayMenu();
                String operationNumberInput = scanner.nextLine().trim();

                if(operationNumberInput.isEmpty()){
                    throw new InvalidChoiceException("CHOICE CANNOT BE EMPTY");
                }

                if(!operationNumberInput.matches("\\d")){
                    throw new InvalidChoiceException("CHOICE MUST BE NUMERIC (A SINGLE DIGIT ONLY)");
                }
                int operationNumber = Integer.parseInt(operationNumberInput);

                switch (operationNumber){
                    case 1: {
                        System.out.print("Enter Customer Name : ");
                        String customerName = scanner.nextLine().trim();
                        System.out.print("Enter Account Number : ");
                        String accountNumberInput = scanner.nextLine().trim();
                        System.out.println("\n-----------------------------------------");
                        System.out.println("THIS TASK WAS SUBMITTED BY : "+Thread.currentThread().getName()+" thread");
                        Future<?> future = executor.submit(()-> {
                            System.out.println("AND IT WAS EXECUTED BY : "+Thread.currentThread().getName());
                            System.out.println("-----------------------------------------");
                            AtmOperations.createBankAccount(customerName, accountNumberInput);
                        });
                        future.get();
                        break;
                    }

                    case 2: {
                        System.out.print("Enter Account number : ");
                        String accountNumberInput = scanner.nextLine().trim();
                        System.out.print("Enter the amount to be deposited : ");
                        String amountInput = scanner.nextLine().trim();
                        System.out.println("\n-----------------------------------------");
                        System.out.println("THIS TASK WAS SUBMITTED BY : "+Thread.currentThread().getName()+" thread");
                        Future<BankAccount> future = executor.submit(() -> {
                            System.out.println("AND IT WAS EXECUTED BY : "+Thread.currentThread().getName());
                            System.out.println("-----------------------------------------");
                            return AtmOperations.deposit(accountNumberInput, amountInput);
                        });
                        BankAccount account = future.get();
                        double updatedBalance = account.getAccountBalance();
                        double previousBalance = updatedBalance - Double.parseDouble(amountInput);
                        System.out.println(
                                "AMOUNT "+amountInput+" DEPOSITED SUCCESSFULLY to ACCOUNT NUMBER -> "+accountNumberInput+
                                "\nPrevious Balance -> "+previousBalance+" || Updated Balance -> "+account.getAccountBalance());
                        break;
                    }

                    case 3: {
                        System.out.print("Enter Account number : ");
                        String accountNumberInput = scanner.nextLine().trim();
                        System.out.print("Enter the amount to be withdrawn : ");
                        String amountInput = scanner.nextLine().trim();
                        System.out.println("\n-----------------------------------------");
                        System.out.println("THIS TASK WAS SUBMITTED BY : "+Thread.currentThread().getName()+" thread");
                        Future<BankAccount> future = executor.submit(() -> {
                            System.out.println("AND IT WAS EXECUTED BY : "+Thread.currentThread().getName());
                            System.out.println("-----------------------------------------");
                            return AtmOperations.withdraw(accountNumberInput, amountInput);
                        });
                        BankAccount account = future.get();
                        double updatedBalance = account.getAccountBalance();
                        double previousBalance = updatedBalance - Double.parseDouble(amountInput);
                        System.out.println(
                                "AMOUNT "+amountInput+" WITHDRAWN SUCCESSFULLY FROM ACCOUNT NUMBER -> "+accountNumberInput+
                                "\nPrevious Balance -> "+previousBalance+" || Updated Balance -> "+account.getAccountBalance());
                        break;
                    }

                    case 4:{
                        System.out.print("Enter Account Number : ");
                        String accountNumberInput = scanner.nextLine().trim();
                        System.out.println("\n-----------------------------------------");
                        System.out.println("THIS TASK WAS SUBMITTED BY : "+Thread.currentThread().getName()+" thread");
                        Future<BankAccount> future = executor.submit(()->{
                            System.out.println("AND IT WAS EXECUTED BY : "+Thread.currentThread().getName());
                            System.out.println("-----------------------------------------");
                            return AtmOperations.searchBankAccount(accountNumberInput);
                        });
                        BankAccount account = future.get();
                        System.out.println("ACCOUNT DETAILS FOUND WITH THE FOLLOWING CREDENTIALS:\n" + account);
                        break;
                    }

                    case 5:{
                        System.out.print("Enter Account Number : ");
                        String accountNumberInput = scanner.nextLine().trim();
                        System.out.println("\n-----------------------------------------");
                        System.out.println("THIS TASK WAS SUBMITTED BY : "+Thread.currentThread().getName()+" thread");
                        Future<BankAccount> future = executor.submit(()->{
                            System.out.println("AND IT WAS EXECUTED BY : "+Thread.currentThread().getName());
                            System.out.println("-----------------------------------------");
                            return AtmOperations.checkAccountBalance(accountNumberInput);
                        });

                        BankAccount account = future.get();
                        System.out.println("AVAILABLE BALANCE IN ACCOUNT NUMBER " + accountNumberInput + " is -> " + account.getAccountBalance());
                        break;
                    }

                    case 6:{
                        System.out.println("\n-----------------------------------------");
                        System.out.println("THIS TASK WAS SUBMITTED BY : "+Thread.currentThread().getName()+" thread");
                        Future<HashMap<Integer, BankAccount>> future = executor.submit(()->{
                            System.out.println("AND IT WAS EXECUTED BY : "+Thread.currentThread().getName());
                            System.out.println("-----------------------------------------");
                            return AtmOperations.showAllAccounts();
                        });
                        HashMap<Integer, BankAccount> accounts = future.get();
                        for(BankAccount account : accounts.values()) {
                            System.out.println(account);
                            System.out.println("                     ------*------*------*------*------");
                        }
                        break;
                    }

                    case 7:{
                        executor.shutdown();
                        System.out.println("Thank you for using ATM Transaction System!");
                        return;
                    }

                    default:{
                        System.out.println("Invalid choice. Please enter a number between 1 and 7.");
                        break;
                    }
                }
            }
            catch (ATMException e){
                System.out.println("\nERROR: "+e.getMessage());
            }
            catch (Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}