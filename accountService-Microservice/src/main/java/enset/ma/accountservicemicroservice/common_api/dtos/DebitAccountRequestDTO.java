package enset.ma.accountservicemicroservice.common_api.dtos;

import lombok.Builder;
import lombok.Getter;

@Builder
public class DebitAccountRequestDTO {

    private String accountId;
    private double amount;
    private String currency;

    public DebitAccountRequestDTO() {
    }

    public DebitAccountRequestDTO(String accountId, double amount, String currency) {
        this.accountId = accountId;
        this.amount = amount;
        this.currency = currency;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }
}
