package enset.ma.accountservicemicroservice.common_api.command;

import lombok.*;

@ToString
public class CreateAccountCommand extends BaseCommand<String> {

     private double balance;
    private  String currency;

    public CreateAccountCommand(String id, double balance, String currency) {
        super(id);
        this.balance = balance;
        this.currency = currency;
    }

    public double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public  String getId(){
        return  super.getId();
    }
}
