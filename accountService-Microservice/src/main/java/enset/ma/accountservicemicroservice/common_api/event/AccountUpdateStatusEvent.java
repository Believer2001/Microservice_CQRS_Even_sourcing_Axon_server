package enset.ma.accountservicemicroservice.common_api.event;

import enset.ma.accountservicemicroservice.common_api.enums.AccountStatus;

public class AccountUpdateStatusEvent extends  BaseEvent<String> {
    private AccountStatus status;

    public AccountUpdateStatusEvent(String accountId, AccountStatus status) {
        super(accountId);
        this.status = status;
    }
    public AccountStatus getStatus() {
        return status;
    }

    public String getId() {
        return super.getId();
    }



}
