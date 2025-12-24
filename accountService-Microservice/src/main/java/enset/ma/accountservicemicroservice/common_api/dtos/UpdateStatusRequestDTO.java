package enset.ma.accountservicemicroservice.common_api.dtos;

import enset.ma.accountservicemicroservice.common_api.enums.AccountStatus;
import lombok.Builder;
import lombok.Getter;

@Builder
public class UpdateStatusRequestDTO {
    private String accountId;
    private AccountStatus status;

    public UpdateStatusRequestDTO() {
    }


    public UpdateStatusRequestDTO(String accountId, AccountStatus status) {
        this.accountId = accountId;
        this.status = status;
    }

    public String getAccountId() {
        return accountId;
    }

    public AccountStatus getStatus() {
        return status;
    }
}
