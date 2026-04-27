package ru.etu;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.etu.configuration.AppConfig;
import ru.etu.service.AccountService;
import ru.etu.service.BankingFacade;
import ru.etu.service.UserService;

public class Main {
    static void main() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        ConsoleListener consoleListener = context.getBean(ConsoleListener.class);

        System.out.println("MiniBank started: type EXIT to stop");
        System.out.println("Available commands: USER_CREATE, SHOW_ALL_USERS, ACCOUNT_CREATE,\n" +
                "ACCOUNT_DEPOSIT, ACCOUNT_WITHDRAW, ACCOUNT_TRANSFER, ACCOUNT_CLOSE, EXIT");
        consoleListener.startListening();
//        BankingFacade bankingFacade = context.getBean(BankingFacade.class);
//        bankingFacade.createUserWithAccount("Roma");
//        bankingFacade.createUserWithAccount("John");
//        bankingFacade.createUserWithAccount("Jane");
//
//        bankingFacade.createAccountWithUser(1);
//        bankingFacade.createAccountWithUser(3);
//
//        AccountService accountService = context.getBean(AccountService.class);
//        System.out.println(accountService.deposit(4, 20000));
//
//        System.out.println(accountService.withdraw(4,300));
//        System.out.println(accountService.withdraw(5,50000));
//
//        System.out.println(accountService.transfer(5,1,490));
//        System.out.println(accountService.transfer(4,1,2000));
//
//        System.out.println(bankingFacade.closeAccount(4));
//        System.out.println(bankingFacade.closeAccount(2));
//
//        UserService userService = context.getBean(UserService.class);
//
//        System.out.println(userService.showAllUsers());
    }
}
