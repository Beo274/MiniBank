package ru.etu.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
//import ru.etu.ConsoleListener;
import ru.etu.service.AccountService;
import ru.etu.service.UserService;

@Configuration
@PropertySource("classpath:application.properties")
@ComponentScan("ru.etu")
public class AppConfig {

//    @Bean
//    public UserService userService() {
//        return new UserService();
//    }
//
//    @Bean
//    public AccountService accountService() {
//        return new AccountService();
//    }
//
//    @Bean
//    public ConsoleListener consoleListener() {
//        return new ConsoleListener();
//    }
}
