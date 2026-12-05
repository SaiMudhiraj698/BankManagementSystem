package repository;

import model.Transaction;

import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {
    private static List<Transaction> list = new ArrayList<>();
    public static void addTransaction(Transaction transaction) {
        list.add(transaction);
    }
    public static void getTransactionsHistory(String accountNumber) {
        for(Transaction transaction:list){
            if(transaction.getReceiverAccountNumber()!=null && transaction.getReceiverAccountNumber().equals(accountNumber)
                    || transaction.getSenderAccountNumber()!=null && transaction.getSenderAccountNumber().equals(accountNumber) ){
                transaction.printTransaction(transaction.getReceiverAccountNumber(),transaction.getSenderAccountNumber(),transaction);
            }
        }
    }
}
