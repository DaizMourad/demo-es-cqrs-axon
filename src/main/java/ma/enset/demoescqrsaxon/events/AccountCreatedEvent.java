package ma.enset.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ma.enset.demoescqrsaxon.enums.AccountStatus;
@Getter @AllArgsConstructor
public class AccountCreatedEvent {
    private String accountId;
    private double initialBalance;
    private AccountStatus accountStatus;
    private String currency;
}
