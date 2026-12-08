package ManagingState.DesingATM.State;

import ManagingState.DesingATM.Enums.ATMState;
import ManagingState.DesingATM.Exceptions.ATMException;
import ManagingState.DesingATM.Models.Account;
import ManagingState.DesingATM.Models.Card;
import ManagingState.DesingATM.Service.ATM;

public class CardInsertedState implements ATMStateHandler {
    @Override
    public void insertCard(ATM atm, Card card) {
        throw new ATMException("A card is already inserted");
    }

    @Override
    public void authenticate(ATM atm, String pin) {
        // TODO: Authenticate the PIN and move to the AUTHENTICATED state.
        // 1. Call the bank service to authenticate the current card's number and the given PIN.
        // 2. Store the returned account as the current account on the ATM.
        // 3. Set the ATM state to AUTHENTICATED.
        // 4. Print: Authentication successful for card <cardNumber>
        Account account=atm.getBankService().authenticate(atm.getCurrentCard().getCardNumber(),atm.getCurrentCard().getPin());
        atm.setCurrentAccount(account);
        atm.setState(ATMState.AUTHENTICATED);
        System.out.println("Authentication successful for card " +
                atm.getCurrentCard().getCardNumber());
    }

    @Override
    public void withdraw(ATM atm, double amount) {
        throw new ATMException("Please authenticate first");
    }

    @Override
    public void deposit(ATM atm, double amount) {
        throw new ATMException("Please authenticate first");
    }

    @Override
    public double checkBalance(ATM atm) {
        throw new ATMException("Please authenticate first");
    }

    @Override
    public void ejectCard(ATM atm) {
        // TODO: Eject the card and return to the IDLE state.
        // 1. Clear the current card on the ATM.
        // 2. Set the ATM state to IDLE.
        // 3. Print: Card ejected successfully
        atm.setCurrentCard(null);
        atm.setState(ATMState.IDLE);
        System.out.println("Card ejected successfully");
    }
}