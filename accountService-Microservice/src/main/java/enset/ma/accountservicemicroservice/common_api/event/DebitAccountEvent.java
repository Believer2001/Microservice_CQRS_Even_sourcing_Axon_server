package enset.ma.accountservicemicroservice.common_api.event;

import lombok.Builder;
import lombok.ToString;

@ToString
public class DebitAccountEvent extends BaseEvent<String> {
    private double amount;
    private String currency;
    public DebitAccountEvent(String accountId, double amount, String currency) {
        super(accountId);
        this.amount = amount;
        this.currency = currency;
    }

    @Override
    public String getId() {
        return super.getId();
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }
}
