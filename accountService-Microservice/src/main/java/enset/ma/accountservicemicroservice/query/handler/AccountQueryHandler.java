package enset.ma.accountservicemicroservice.query.handler;

import enset.ma.accountservicemicroservice.query.entities.Account;
import enset.ma.accountservicemicroservice.query.entities.AccountTransaction;
import enset.ma.accountservicemicroservice.query.queries.GetAccountById;
import enset.ma.accountservicemicroservice.query.queries.GetAccountTransationById;
import enset.ma.accountservicemicroservice.query.queries.GetAllAccounts;
import enset.ma.accountservicemicroservice.query.repository.AccountRepository;
import enset.ma.accountservicemicroservice.query.repository.AccountTransactionRepository;
import lombok.AllArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AccountQueryHandler {
    AccountRepository accountRepository;
    AccountTransactionRepository accountTransactionRepository;
    @QueryHandler
    public List<Account> on(GetAllAccounts query){
        return accountRepository.findAll();
    }


    @QueryHandler
    public Account on(GetAccountById   query, AccountQueryHandler queryHandler){
        return accountRepository.findById(query.getAccountId()).orElse(null);
    }

    @QueryHandler
    public List<AccountTransaction> on(GetAccountTransationById query){
         Account account=accountRepository.findById(query.getAccountId()).orElse(null);

                return account.getTransactions();

    }


}
