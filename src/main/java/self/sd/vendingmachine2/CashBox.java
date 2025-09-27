package self.sd.vendingmachine2;

import java.util.HashMap;
import java.util.Map;

/**
 * Cash handling component for the vending machine.
 * Assumes an infinite supply of each denomination for returning change.
 * Singleton to represent a single cash module in the machine.
 */
public final class CashBox {
  private static CashBox instance = null;

  private CashBox() {
  }

  /**
   * Returns the single {@link CashBox} instance (lazy initialized).
   */
  public static CashBox getInstance() {
    if (instance == null) {
      instance = new CashBox();
    }
    return instance;
  }

  /**
   * Computes change to return for the provided amount using a greedy strategy.
   * The result map contains denomination names mapped to their counts.
   *
   * @param amount non-negative integer amount to return as change
   * @return map of denomination name to count
   */
  public Map<String, Integer> returnChange(int amount) {
    Map<String, Integer> changeToReturn = new HashMap<>();
    if (amount <= 0) {
      return changeToReturn;
    }

    // Greedy over fixed set of denominations
    int[] values = {100, 50, 20, 10, 5, 2, 1};
    Denomination[] denoms = {
        Denomination.HUNDRED,
        Denomination.FIFTY,
        Denomination.TWENTY,
        Denomination.TEN,
        Denomination.FIVE,
        Denomination.TWO,
        Denomination.ONE
    };

    for (int i = 0; i < values.length; i++) {
      int value = values[i];
      int count = amount / value;
      changeToReturn.put(denoms[i].name(), count);
      amount = amount % value;
    }
    return changeToReturn;
  }
}
