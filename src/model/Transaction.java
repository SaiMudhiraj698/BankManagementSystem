package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Transaction {
    private long transactionId=0;
    private static long i= 0;
    private String receiverAccountNumber;
    private String senderAccountNumber;
    private double amount;
    private TransactionType transactionType;
    private String date;
    public Transaction(String receiverAccountNumber,String senderAccountNumber, double amount, TransactionType transactionType) {
        this.transactionId = i++;
        this.receiverAccountNumber =receiverAccountNumber;
        this.senderAccountNumber = senderAccountNumber;
        this.amount = amount;
        this.transactionType = transactionType;
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        date = now.format(formatter);
    }

    public String getReceiverAccountNumber() {
        return receiverAccountNumber;
    }

    public String getSenderAccountNumber() {
        return senderAccountNumber;
    }

    public void printTransaction(String receiverAccountNumber, String senderAccountNumber, Transaction transaction) {
        System.out.println("Sender AccountNumber ID: " + senderAccountNumber
                + "Receiver AccountNumber ID: " + receiverAccountNumber
                + "TransactionID "+transaction.transactionId
                + "Transaction Type: " + transactionType+" Amount "+ amount+" Date "+date);
    }
}

