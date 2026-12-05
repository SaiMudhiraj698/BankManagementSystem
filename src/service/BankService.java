package service;

import exception.AccountNotFoundException;
import model.Account;
import model.Customer;
import repository.AccountRepository;

public class BankService {
    private String name;
    private String address;
    private String phone;
    private long accountNumber;
    public BankService(String name, String address, String phone) {
        this.name = name;
        this.phone = phone;
        this.address = address;
        setAccount();
    }
    public long getAccountNumber() {
        return this.accountNumber;
    }
    private void setAccount() {
        try {
            accountNumber = (long) (Math.random() * Math.pow(10.0, 12.0));
            while (AccountRepository.accountExistk(String.valueOf(accountNumber))) {
                accountNumber = (long) (Math.random() * Math.pow(10.0, 12.0));
            }
            this.accountNumber = accountNumber;
            Customer customer = new Customer(name, address, phone);
            Account.createAccount(accountNumber, customer);
        }
        catch (AccountNotFoundException e){
            System.err.println(e.getMessage());
        }

    }
}