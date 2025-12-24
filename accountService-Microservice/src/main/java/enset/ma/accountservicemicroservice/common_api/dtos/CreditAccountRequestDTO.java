package enset.ma.accountservicemicroservice.common_api.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@ToString
@AllArgsConstructor
public class CreditAccountRequestDTO {
    String accountId;
    double amount;
    String currency;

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
