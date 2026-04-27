package ru.etu.service;

import org.springframework.stereotype.Component;
import ru.etu.configuration.AccountProperties;
import ru.etu.entity.Account;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

@Component
public class AccountService {
    private final Map<Integer, Account> accounts;
    private final AccountProperties properties;

    public AccountService(AccountProperties properties) {
        accounts = new HashMap<>();
        this.properties = properties;
    }

    public Account createAccount(int userId) {
        int newId = accounts.size()+1;
        Account account = new Account(newId, userId, properties.getDefaultAmount());
        accounts.put(account.getId(), account);
        return account;
    }

    public String deposit(int accountId, double amount) {
        if (amount <= 0) return "Invalid amount";
        Account account = accounts.get(accountId);
        if (account == null) {
            return "Account not found";
        }
        account.setMoneyAmount(account.getMoneyAmount() + amount);
        return "Successfully deposited " + amount + ". New balance: " + account.getMoneyAmount();
    }

    public String withdraw(int accountId, double amount) {
        if (amount <= 0) return "Invalid amount";
        Account account = accounts.get(accountId);
        if (account == null) return  "Account not found";
        if (account.getMoneyAmount() < amount) return "Insufficient funds in the account";
        account.setMoneyAmount(account.getMoneyAmount() - amount);
        return  "Successfully withdrawn " + amount + ". New balance: " + account.getMoneyAmount();
    }

    public String transfer(int senderId, int receiverId, double amount) {
        if (amount <= 0) return "Invalid amount";
        Account sender = accounts.get(senderId);
        Account receiver = accounts.get(receiverId);
        if (sender == null) return   "Sender not found";
        if (receiver == null) return "Receiver not found";

        double amountToTransfer;
        DecimalFormat df = new DecimalFormat("#.##");
        if (sender.getUserId().equals(receiver.getUserId())) {
            amountToTransfer = amount;
        } else {
            amountToTransfer = Double.parseDouble(df.format(amount + amount * properties.getTransferCommission()));
        }
        if (sender.getMoneyAmount() < amountToTransfer) return "Insufficient funds in the account";

        sender.setMoneyAmount(Double.parseDouble(df.format(sender.getMoneyAmount() - amountToTransfer)));
        receiver.setMoneyAmount(Double.parseDouble(df.format(receiver.getMoneyAmount() + amount * (1 - properties.getTransferCommission()))));
        return  "Successfully transferred " + amount + ". Receiver's balance = " + receiver.getMoneyAmount() + ". Sender's balance = " + sender.getMoneyAmount();
    }

    public Account closeAccount(int accountId) {
        Account account = accounts.get(accountId);
        if (account == null) return null;
        return  account;
    }
}
