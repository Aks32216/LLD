package ManagingState.DesingATM.Handlers;

import ManagingState.DesingATM.Enums.Denomination;

import java.util.Map;

public interface CashHandler {
    void setNextHandler(CashHandler handler);
    void dispense(int amount, Map<Denomination, Integer> result);
}
