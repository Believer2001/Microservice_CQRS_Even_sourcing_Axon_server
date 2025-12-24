package enset.ma.accountservicemicroservice.query.repository;

import enset.ma.accountservicemicroservice.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AccountRepository extends JpaRepository<Account, String> {

}
