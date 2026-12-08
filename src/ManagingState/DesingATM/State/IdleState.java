package ManagingState.DesingATM.State;

import ManagingState.DesingATM.Enums.ATMState;
import ManagingState.DesingATM.Exceptions.ATMException;
import ManagingState.DesingATM.Models.Card;
import ManagingState.DesingATM.Service.ATM;

public class IdleState implements ATMStateHandler {
    @Override
    public void insertCard(ATM atm, Card card) {
        // TODO: Accept the card and move to the CARD_INSERTED state.
        // 1. Store the card as the current card on the ATM.
        // 2. Set the ATM state to CARD_INSERTED.
        // 3. Print: Card <cardNumber> inserted successfully
        atm.setCurrentCard(card);
        atm.setState(ATMState.CARD_INSERTED);
        System.out.println("Card " + card.getCardNumber() + " inserted successfully");
    }

    @Override
    public void authenticate(ATM atm, String pin) {
        throw new ATMException("Please insert a card first");
    }

    @Override
    public void withdraw(ATM atm, double amount) {
        throw new ATMException("Please insert a card first");
    }

    @Override
    public void deposit(ATM atm, double amount) {
        throw new ATMException("Please insert a card first");
    }

    @Override
    public double checkBalance(ATM atm) {
        throw new ATMException("Please insert a card first");
    }

    @Override
    public void ejectCard(ATM atm) {
        throw new ATMException("No card to eject");
    }
}