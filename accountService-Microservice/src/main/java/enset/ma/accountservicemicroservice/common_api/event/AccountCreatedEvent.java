package enset.ma.accountservicemicroservice.common_api.event;


import enset.ma.accountservicemicroservice.common_api.enums.AccountStatus;
import lombok.Getter;
import lombok.ToString;

@Getter
public class AccountCreatedEvent  extends BaseEvent<String> {
    private double initialBalance;
    private String currency;
    private AccountStatus status;

    public AccountCreatedEvent(String id, double initialBalance, String currency, AccountStatus status) {
        super(id);
        this.initialBalance = initialBalance;
        this.currency = currency;
        this.status = status;
    }

    public double getInitialBalance() {
        return initialBalance;
    }

    public String getCurrency() {
        return currency;
    }

    public AccountStatus getStatus() {
        return status;
    }


    public  String getId() {
        return super.getId();
    }
}
