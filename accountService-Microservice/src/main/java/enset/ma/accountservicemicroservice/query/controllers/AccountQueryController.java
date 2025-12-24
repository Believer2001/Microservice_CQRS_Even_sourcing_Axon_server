package enset.ma.accountservicemicroservice.query.controllers;


import enset.ma.accountservicemicroservice.query.entities.Account;
import enset.ma.accountservicemicroservice.query.queries.GetAccountById;
import enset.ma.accountservicemicroservice.query.queries.GetAccountTransationById;
import enset.ma.accountservicemicroservice.query.queries.GetAllAccounts;
import lombok.AllArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@AllArgsConstructor
@RestController
@RequestMapping("/queries/accounts")
public class AccountQueryController {
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Account>> getAllAccounts() {

        return queryGateway.query(new GetAllAccounts(),
                ResponseTypes.multipleInstancesOf(Account.class));
    }
    @GetMapping("/{accountId}")
    public CompletableFuture<Account> getAccountById(@PathVariable String accountId) {
        return queryGateway.query(
                new GetAccountById(accountId),
                ResponseTypes.instanceOf(Account.class)
        );
    }
    @GetMapping("/transactions/{accountId}")
    public CompletableFuture<List<Object>> getAccountTransactions(@PathVariable String accountId) {
        return queryGateway.query(
                new GetAccountTransationById(accountId),
                ResponseTypes.multipleInstancesOf(Object.class)
        );
    }

    @ExceptionHandler
    public String handleException(Exception e) {
        return e.getMessage();
    }
}
