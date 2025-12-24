package enset.ma.accountservicemicroservice.common_api.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;


@AllArgsConstructor
public class CreateAccountRequestDTO {

    String currency;
    double initialBalance;

    public String getCurrency() {
        return currency;
    }

    public double getInitialBalance() {
        return initialBalance;
    }
}
