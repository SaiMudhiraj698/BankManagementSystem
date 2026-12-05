package model;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import repository.AccountRepository;
import java.time.LocalDateTime;

public class Account {
    private String accountNumber;
    private Customer customer;
    private double balance=0;
    private LocalDateTime dateTime;
    private Account(Customer customer,String accountNumber) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.dateTime = LocalDateTime.now();
    }

    public static void createAccount(long accountNumber,Customer customer) {
            AccountRepository.addAccount(String.valueOf(accountNumber),new Account(customer,String.valueOf(accountNumber)));
    }
    public static  Account getAccount(String accountNumber) throws AccountNotFoundException {
        return AccountRepository.getAccount(accountNumber);
    }

    public double getBalance() {
        return this.balance;
    }

    public void withdraw(double money) throws InsufficientBalanceException, InvalidAmountException {
        if(money<=0){
            throw new InvalidAmountException("Invalid Amount");
        }
        if(balance<money){
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        this.balance -= money;
    }
    public void printAccount(){
        System.out.println("Mr/Ms "+customer.getName()+" Your Account No is "+this.accountNumber+" Created at "+Customer.branch+" Branch"+" having balance "+this.balance);
    }
    public void deposit(double money) throws  InvalidAmountException {
        if(money<=0){
            throw new InvalidAmountException("Invalid Amount");
        }
        this.balance += money;
    }

}
