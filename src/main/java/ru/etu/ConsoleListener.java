package ru.etu;

import org.springframework.stereotype.Component;
import ru.etu.service.AccountService;
import ru.etu.service.BankingFacade;
import ru.etu.service.UserService;

import java.util.Scanner;

@Component
public class ConsoleListener {
    private final UserService userService;
    private final AccountService accountService;
    private final BankingFacade bankingFacade;

    public ConsoleListener(UserService userService, AccountService accountService, BankingFacade bankingFacade) {
        this.userService = userService;
        this.accountService = accountService;
        this.bankingFacade = bankingFacade;
    }

    public void startListening() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Enter command:");
            String command = scanner.nextLine();
            switch (command) {
                case "USER_CREATE":
                    System.out.println("Enter login:");
                    String login = scanner.nextLine();
                    System.out.println(bankingFacade.createUserWithAccount(login));
                    break;
                case "SHOW_ALL_USERS":
                    System.out.println(userService.showAllUsers());
                    break;
                case "ACCOUNT_CREATE":
                    System.out.println("Enter user id:");
                    int userId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println(bankingFacade.createAccountWithUser(userId));
                    break;
                case "ACCOUNT_DEPOSIT":
                    System.out.println("Enter account id:");
                    int accountId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter amount to deposit:");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println(accountService.deposit(accountId, amount));
                    break;
                case "ACCOUNT_WITHDRAW":
                    System.out.println("Enter account id:");
                    int withdrawAccountId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter amount to withdraw:");
                    double withdrawAmount = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println(accountService.withdraw(withdrawAccountId, withdrawAmount));
                    break;
                case "ACCOUNT_TRANSFER":
                    System.out.println("Enter sender account id:");
                    int senderId  = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter receiver account id:");
                    int receiverId = scanner.nextInt();
                    System.out.println("Enter amount to transfer:");
                    double transferAmount = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println(accountService.transfer(senderId, receiverId, transferAmount));
                    break;
                case "ACCOUNT_CLOSE":
                    System.out.println("Enter account id to close:");
                    int closedAccountId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println(bankingFacade.closeAccount(closedAccountId));
                    break;
                case "EXIT":
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid command");
            }
        }
    }
}
