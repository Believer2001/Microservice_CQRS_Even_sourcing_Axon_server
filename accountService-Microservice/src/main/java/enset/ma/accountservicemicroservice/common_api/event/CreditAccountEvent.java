package enset.ma.accountservicemicroservice.common_api.event;

public class CreditAccountEvent extends  BaseEvent<String>{
    private double amount;
    private String currency;

    public CreditAccountEvent(String id, double amount, String currency) {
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

    public  String getId() {
        return super.getId();
    }

}
