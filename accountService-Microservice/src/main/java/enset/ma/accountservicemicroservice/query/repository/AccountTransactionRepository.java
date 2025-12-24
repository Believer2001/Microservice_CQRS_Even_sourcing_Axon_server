package enset.ma.accountservicemicroservice.query.repository;

import enset.ma.accountservicemicroservice.query.entities.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountTransactionRepository extends JpaRepository<AccountTransaction, Long> {
}
