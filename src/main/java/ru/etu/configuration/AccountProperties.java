package ru.etu.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AccountProperties {
    @Value("${account.default-amount}")
    private Integer defaultAmount;

    @Value("${account.transfer-commission}")
    private Double transferCommission;

    public Integer getDefaultAmount() {
        return defaultAmount;
    }

    public Double getTransferCommission() {
        return transferCommission;
    }
}
