package enset.ma.accountservicemicroservice.common_api.command;

import enset.ma.accountservicemicroservice.common_api.enums.AccountStatus;

public class UpdateAccountStatusCommand  extends BaseCommand<String> {
    private AccountStatus status;

    public UpdateAccountStatusCommand(String accountId, AccountStatus status) {
        super(accountId);
        this.status = status;
    }

    public String getId() {
        return super.getId();
    }

    public AccountStatus getStatus() {
        return status;
    }

}
