package enset.ma.accountservicemicroservice.query.entities;

import enset.ma.accountservicemicroservice.common_api.enums.AccountStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.bind.annotation.BindParam;

import java.time.Instant;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Account {
    @Id
    private  String accountId;
    private double amount;
    private String currency;
    private   Instant dateCreated;
    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;
    @OneToMany(mappedBy ="account",fetch = FetchType.LAZY)
    private List<AccountTransaction> transactions;
}
