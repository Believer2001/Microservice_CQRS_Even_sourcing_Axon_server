package enset.ma.accountservicemicroservice.common_api.command;

import lombok.ToString;

@ToString
public class DebitAccountCommand extends BaseCommand<String> {
    private double amount;
    private String currency;
    private String description;

    public DebitAccountCommand(String id, double amount, String currency) {
        super(id);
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
        return  super.getId();
  }

}
