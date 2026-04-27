package ru.etu.entity;

import java.util.ArrayList;
import java.util.List;

public class User {
    private Integer id;
    private String login;
    List<Account> accountList;

    public User(int id, String login) {
        this.id = id;
        this.login = login;
        accountList = new ArrayList<Account>();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    public void setAccountList(List<Account> accountList) {
        this.accountList = accountList;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", accountList=" + accountList +
                "}\n";
    }
}
