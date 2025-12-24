package enset.ma.accountservicemicroservice.commands.controllers;


import enset.ma.accountservicemicroservice.common_api.command.CreateAccountCommand;
import enset.ma.accountservicemicroservice.common_api.command.CreditAccountCommand;
import enset.ma.accountservicemicroservice.common_api.command.DebitAccountCommand;
import enset.ma.accountservicemicroservice.common_api.command.UpdateAccountStatusCommand;
import enset.ma.accountservicemicroservice.common_api.dtos.CreateAccountRequestDTO;
import enset.ma.accountservicemicroservice.common_api.dtos.CreditAccountRequestDTO;
import enset.ma.accountservicemicroservice.common_api.dtos.DebitAccountRequestDTO;
import enset.ma.accountservicemicroservice.common_api.dtos.UpdateStatusRequestDTO;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
@AllArgsConstructor
public class AccountCommandController {

    CommandGateway commandGateway;
    EventStore eventStore;



    @PostMapping("/create")
    public  CompletableFuture<String> CreeateAccount(@RequestBody CreateAccountRequestDTO requestDTO) {


        CompletableFuture<String> result= commandGateway.send(new CreateAccountCommand(
                UUID.randomUUID().toString(),
                requestDTO.getInitialBalance(),
                requestDTO.getCurrency()
        ));

        return result;
    }


    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO requestDTO){

        CompletableFuture<String> result = commandGateway.send(new CreditAccountCommand(
                requestDTO.getAccountId(),
                requestDTO.getAmount(),
                requestDTO.getCurrency()
        ));
        return result;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO requestDTO){
        CompletableFuture<String> result= commandGateway.send(  new DebitAccountCommand(
                requestDTO.getAccountId(),
                requestDTO.getAmount(),
                requestDTO.getCurrency()
        ) );
        return result;
    }


    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateAccountStatus(@RequestBody UpdateStatusRequestDTO requestDTO){
        CompletableFuture<String> result= commandGateway.send(
                new UpdateAccountStatusCommand(
                        requestDTO.getAccountId(),
                        requestDTO.getStatus()
                )
        );

        return result;
    }

    @GetMapping("/eventStore/{accountId}")
    public Stream getEvents(@PathVariable String accountId){
        return eventStore.readEvents(accountId).asStream();

    }



    // pour caper les execptioon is
    @ExceptionHandler
    public String  handleException(Exception e){
        return e.getMessage();
    }
}
