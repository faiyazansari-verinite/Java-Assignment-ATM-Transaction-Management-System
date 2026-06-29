import Custom_Exceptions.ATMException;
import Custom_Exceptions.InvalidChoiceException;

import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void displayMenu() {
        System.out.println("\n      ATM TRANSACTION SYSTEM - MENU");
        System.out.println("------------------------------------");
        System.out.println("1. Create Bank Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Search Account");
        System.out.println("5. Check Account Balance");
        System.out.println("6. Show All Accounts");
        System.out.println("7. Exit");
        System.out.println("-------------------------------------");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {

        ATM_AccountOperations AtmOperations = new ATM_AccountOperations();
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
                        AtmOperations.createBankAccount();
                        break;
                    }

                    case 2: {
                        AtmOperations.deposit();
                        break;
                    }

                    case 3: {
                        AtmOperations.withdraw();
                        break;
                    }

                    case 4:{
                        AtmOperations.searchBankAccount();
                        break;
                    }

                    case 5:{
                        AtmOperations.checkAccountBalance();
                        break;
                    }

                    case 6:{
                        AtmOperations.showAllAccounts();
                        break;
                    }

                    case 7:{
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
        }
    }
}