package enset.ma.accountservicemicroservice.query.entities;


import enset.ma.accountservicemicroservice.common_api.enums.AccountTransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class AccountTransaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    int transactionId;
    double amount;
    @Enumerated(EnumType.STRING)
    private AccountTransactionType type;
    private Instant dateTransaction;
    @ManyToOne
    private Account account;



}
