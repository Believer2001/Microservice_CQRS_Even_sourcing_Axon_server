package enset.ma.accountservicemicroservice.common_api.command;


import lombok.Builder;
import lombok.ToString;


@ToString
public class CreditAccountCommand extends BaseCommand<String> {

    private  double amount;
    private  String currency;


    public CreditAccountCommand(String accountId, double amount, String currency) {
        super(accountId);
        this.amount = amount;
        this.currency = currency;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getId() {
        return super.getId();
    }
}
