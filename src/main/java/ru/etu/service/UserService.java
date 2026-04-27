package ru.etu.service;

import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;
import ru.etu.entity.Account;
import ru.etu.entity.User;

import java.util.*;

import static java.util.Collections.max;

@Component
public class UserService {
    private final Map<Integer, User> users;

    public UserService() {
        this.users = new HashMap<>();
    }

    public Map<Integer, User> getUsers() {
        return users;
    }

    public User createUser(String login) {
        Collection<String> userNames = users.values().stream().map((User::getLogin)).toList();
        for (String userName : userNames) {
            if (userName.equals(login)) {
                return null;
            }
        }
        int newId = users.size() + 1;

        User user = new User(
                newId,
                login
        );
        users.put(newId, user);
        return user;
    }

    public List<User> showAllUsers() {
        return  new ArrayList<>(users.values());
    }

    public Integer closeAccount(int accountId, int userId, double moneyToAdd) {
        User user = users.get(userId);
        if (user.getAccountList().size() == 1) {
            return null;
        }
        user.getAccountList().remove(userId);
        List<Account> userAccounts = user.getAccountList();
        userAccounts.getFirst().setMoneyAmount(userAccounts.getFirst().getMoneyAmount() + moneyToAdd);
        return user.getAccountList().size();
    }

}
