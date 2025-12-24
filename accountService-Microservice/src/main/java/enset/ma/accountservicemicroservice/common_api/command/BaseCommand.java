package enset.ma.accountservicemicroservice.common_api.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public  abstract class BaseCommand<T> {
    @TargetAggregateIdentifier
    T id;
    public BaseCommand( T id) {
        this.id = id;
    }

    public T getId() {
        return id;
    }
}
