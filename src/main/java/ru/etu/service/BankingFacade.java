package ru.etu.service;

import org.springframework.stereotype.Component;
import ru.etu.entity.Account;
import ru.etu.entity.User;

@Component
public class BankingFacade {
    private final UserService userService;
    private final AccountService accountService;

    public BankingFacade(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public User createUserWithAccount(String login) {
        User user = userService.createUser(login);
        Account account = accountService.createAccount(user.getId());
        user.getAccountList().add(account);
        return user;
    }

    public String createAccountWithUser(int userId) {
        Account account =  accountService.createAccount(userId);
        userService.getUsers().get(userId).getAccountList().add(account);
        return "Account created";
    }

    public String closeAccount(int accountId) {
        Account account = accountService.closeAccount(accountId);
        double moneyToAdd = account.getMoneyAmount();
        if (userService.closeAccount(accountId, account.getUserId(), moneyToAdd) == null) {
            return "It is not possible to delete a single account";
        }
        return "Account with id = " + accountId + " closed";
    }
}