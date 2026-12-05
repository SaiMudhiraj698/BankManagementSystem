package main;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import model.Account;
import model.Customer;
import model.Transaction;
import model.TransactionType;
import repository.AccountRepository;
import repository.TransactionRepository;
import service.BankService;
import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean flag = true;
        while (flag) {
            System.out.println("Please select your option");
            System.out.println("1. To Create Bank Account");
            System.out.println("2. To Check Details");
            System.out.println("3. To Deposit Money");
            System.out.println("4. To Withdraw Money");
            System.out.println("5. To Get Balance");
            System.out.println("6. To Transfer Money");
            System.out.println("7. To Display All Accounts");
            System.out.println("8. To Display Transaction Details");
            System.out.println("9. To Delete Account Details");
            System.out.println("10. To exit");
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Please enter your name :");
                    String name = input.nextLine();
                    System.out.print("Please enter your address :");
                    String address = input.nextLine();
                    System.out.print("Please enter your phone :");
                    String phone = input.nextLine();
                    System.out.println("We have taken your deatils");
                    BankService bankService=new BankService(name, address, phone);
                    long accountNumber=bankService.getAccountNumber();
                    System.out.println("Your Account Created Successfully");
                    System.out.println("Mr/Ms "+name+" Your Account No is "+accountNumber+" Created at "+Customer.branch+" Branch");
                    break;
                case 2:
                    System.out.print("Please enter your Account Number :");
                    String accountNumber1 = input.nextLine();
                    try {
                    Account acc=Account.getAccount(accountNumber1);
                        acc.printAccount();
                    }
                    catch (AccountNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Please enter your Account Number :");
                        String accountNumber2 = input.nextLine();
                        Account acc=Account.getAccount(accountNumber2);
                        System.out.println("Enter the Amount :");
                        double add=input.nextDouble();
                        input.nextLine();
                        acc.deposit(add);
                        System.out.println("Your Account Balance is "+acc.getBalance());
                        Transaction t=new Transaction(accountNumber2,null,add, TransactionType.DEPOSIT);
                        TransactionRepository.addTransaction(t);
                    }
                    catch (AccountNotFoundException e){
                        System.err.println(e.getMessage());
                    }
                    catch (InvalidAmountException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 4:
                    try{
                        System.out.print("Please enter your Account Number :");
                        String accountNumber2 = input.nextLine();
                        Account acc=Account.getAccount(accountNumber2);
                        System.out.println("Enter the Amount :");
                        double add=input.nextDouble();
                        input.nextLine();
                        acc.withdraw(add);
                        System.out.println("Your Account Balance is "+acc.getBalance());
                        Transaction t=new Transaction(null,accountNumber2,add, TransactionType.WITHDRAW);
                        TransactionRepository.addTransaction(t);
                        TransactionRepository.getTransactionsHistory(accountNumber2);
                    }
                    catch (AccountNotFoundException e){
                        System.err.println(e.getMessage());
                    }
                    catch (InsufficientBalanceException e){
                        System.out.println(e.getMessage());
                    }
                    catch (InvalidAmountException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 5:
                    try{
                        System.out.print("Please enter your Account Number :");
                        String accountNumber2 = input.nextLine();
                        Account acc=Account.getAccount(accountNumber2);
                        System.out.println("Your Account Balance is "+acc.getBalance());
                    }
                    catch (AccountNotFoundException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        System.out.print("Please enter sender's Account Number :");
                        String accountNumber2 = input.nextLine();
                        Account acc1=Account.getAccount(accountNumber2);
                        System.out.println("Enter the Amount :");
                        double sub=input.nextDouble();
                        input.nextLine();
                        System.out.println("Enter recevier's Account Number :");
                        String accountNumber3 = input.nextLine();
                        Account acc2=Account.getAccount(accountNumber3);
                        if (acc1.equals(acc2)) {
                            System.out.println("You can't transfer from your account to your account");
                            break;
                        }
                        acc1.withdraw(sub);
                        acc2.deposit(sub);
                        Transaction t1=new Transaction(null,accountNumber2,sub, TransactionType.WITHDRAW);
                        TransactionRepository.addTransaction(t1);
                        Transaction t2=new Transaction(accountNumber3,null,sub, TransactionType.DEPOSIT);
                        TransactionRepository.addTransaction(t2);
                    }
                    catch (AccountNotFoundException | InsufficientBalanceException | InvalidAmountException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 7:
                    AccountRepository accountRepository=new AccountRepository();
                    accountRepository.printAllAccounts();
                    break;
                case 8:
                    try {
                        System.out.print("Please enter sender's Account Number :");
                        String accountNumber2 = input.nextLine();
                        Account acc1=Account.getAccount(accountNumber2);
                        TransactionRepository.getTransactionsHistory(accountNumber2);
                    }
                    catch (AccountNotFoundException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 9:
                    try {
                        System.out.println("Please enter your Account Number :");
                        String accountNumber2 = input.nextLine();
                        Account acc1=Account.getAccount(accountNumber2);
                        AccountRepository arr=new AccountRepository();
                        arr.deleteAccount(accountNumber2);
                    }
                    catch (AccountNotFoundException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 10:
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid option");

            }
        }
    }
}
