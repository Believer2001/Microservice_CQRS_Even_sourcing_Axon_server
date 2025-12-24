package enset.ma.accountservicemicroservice.query.handler;


import enset.ma.accountservicemicroservice.common_api.enums.AccountTransactionType;
import enset.ma.accountservicemicroservice.common_api.event.AccountCreatedEvent;
import enset.ma.accountservicemicroservice.common_api.event.AccountUpdateStatusEvent;
import enset.ma.accountservicemicroservice.common_api.event.CreditAccountEvent;
import enset.ma.accountservicemicroservice.common_api.event.DebitAccountEvent;
import enset.ma.accountservicemicroservice.query.entities.Account;
import enset.ma.accountservicemicroservice.query.entities.AccountTransaction;
import enset.ma.accountservicemicroservice.query.repository.AccountRepository;
import enset.ma.accountservicemicroservice.query.repository.AccountTransactionRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class AccountEventHandler {
    private  final AccountRepository accountRepository;
    private  final AccountTransactionRepository accountTransactionRepository;

   @EventHandler
    public void  on(AccountCreatedEvent event, EventMessage<AccountCreatedEvent> eventMessage) {
    log.info("=============== insertiing new event accaunt {} ==================", event.getId());

        Account account = new Account();
        account.setAccountId(event.getId());
        account.setAmount(event.getInitialBalance());
        account.setCurrency(event.getCurrency());
        account.setAccountStatus(event.getStatus());
        account.setDateCreated(eventMessage.getTimestamp());
        accountRepository.save(account);

    }
 @EventHandler
    public  void on(AccountUpdateStatusEvent event, EventMessage<AccountUpdateStatusEvent> eventMessage) {
        log.info("=======insertion activation de compte ========");
        Account account = accountRepository.findById(event.getId()).orElseThrow(()-> new RuntimeException("Account not found"));
        account.setAccountStatus(event.getStatus());
        accountRepository.save(account);

    }

    @EventHandler
    public void on(CreditAccountEvent event, EventMessage<DebitAccountEvent> eventMessage) {
        log.info("=============== crediting account {} ==================", event.getId());

       AccountTransaction  accountTransaction = new AccountTransaction();
        accountTransaction.setAmount(event.getAmount());
        accountTransaction.setType(AccountTransactionType.CREDIT);
        accountTransaction.setDateTransaction(eventMessage.getTimestamp());

        Account account = accountRepository.findById(event.getId()).orElse(null);
        if (account == null) {
            account.setAmount(account.getAmount() + event.getAmount());//on met a jour le solde du compte

            List<AccountTransaction> operations= account.getTransactions();
            operations.add( accountTransaction);

            account.setTransactions(operations);

            accountTransaction.setAccount(account);
            accountRepository.save(account);
            accountTransactionRepository.save(accountTransaction);


        }
        }

    @EventHandler
    public void on(DebitAccountEvent event, EventMessage<DebitAccountEvent> eventMessage) {
        log.info("=============== debiting new event account {} ==================", event.getId());

        AccountTransaction  accountTransaction = new AccountTransaction();
        accountTransaction.setAmount(event.getAmount());
        accountTransaction.setType(AccountTransactionType.DEBIT);
        accountTransaction.setDateTransaction(eventMessage.getTimestamp());

        Account account = accountRepository.getReferenceById(event.getId());
        account.setAmount(account.getAmount() - event.getAmount());//on met a jour le solde du compte

        List<AccountTransaction> operations= account.getTransactions();
        operations.add( accountTransaction);

        account.setTransactions(operations);

        accountTransaction.setAccount(account);
        accountRepository.save(account);
        accountTransactionRepository.save(accountTransaction);
    }


}
