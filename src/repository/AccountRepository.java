package repository;

import exception.AccountNotFoundException;
import model.Account;
import java.util.HashMap;

public class AccountRepository {
    private static HashMap<String, Account> accounts = new HashMap<>();
    public static boolean accountExistk(String str) throws AccountNotFoundException {
        return accounts.containsKey(str);
    }
    public static void addAccount(String accountNumber, Account account){
        accounts.put(accountNumber,account);
    }
    public static Account getAccount(String accountNumber) throws AccountNotFoundException {
            if(!accounts.containsKey(accountNumber)){
                throw  new AccountNotFoundException(accountNumber);
            }
            return accounts.get(accountNumber);
    }

    public void printAllAccounts() {
        for(Account account:accounts.values()){
            account.printAccount();
        }
    }
    public void deleteAccount(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if(account.getBalance()>0){
            System.out.println("Account can't be deleted . to delete first withdraw ur money ");
            return;
        }
        accounts.remove(accountNumber);
        System.out.println("Account "+accountNumber+" has been deleted");
    }
}
