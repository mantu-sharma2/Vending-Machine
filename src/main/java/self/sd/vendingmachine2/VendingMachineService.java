package self.sd.vendingmachine2;

import java.util.Map;

/**
 * Core vending machine workflow: availability, balance checking, and transaction.
 */
public class VendingMachineService {
  private final Inventory inventory;
  private final CashBox cashBox;

  public VendingMachineService(){
    inventory = Inventory.getInstance();
    cashBox = CashBox.getInstance();
  }

  /**
   * Checks if the item exists and has quantity > 0.
   */
  public boolean isAvailable(String itemCode) {
    Item item = inventory.getItem(itemCode);
    if (item == null) {
      System.out.println("Item code not found");
      return false;
    }
    if (item.getQuantity() <= 0) {
      System.out.println("Item out of stock");
      return false;
    }
    return true;
  }

  /**
   * Checks if inserted balance is at least the price of the item.
   */
  public boolean isSufficientBalance(String itemCode, Map<String, Integer> insertedCash) {
    Item item = inventory.getItem(itemCode);
    if (item == null) {
      System.out.println("Item code not found");
      return false;
    }
    int amountInserted = Utility.simplifyAmount(insertedCash);
    if (amountInserted < item.getPrice()) {
      System.out.println("Insufficient balance. Please insert more cash.");
      return false;
    }
    return true;
  }

  /**
   * Performs the transaction: decrements inventory and returns change if any.
   */
  public void makeTransaction(String itemCode, Map<String,Integer> insertedCoin){
    Item item = inventory.getItem(itemCode);
    if (item == null) {
      System.out.println("Item code not found");
      return;
    }
    int insertedAmount = Utility.simplifyAmount(insertedCoin);
    if (!inventory.decrementOne(itemCode)) {
      System.out.println("Unable to dispense item (out of stock)");
      return;
    }
    int amountToReturn = insertedAmount - item.getPrice();
    if(amountToReturn>0){
      System.out.println("Please collect your change: "+ amountToReturn);
      Map<String,Integer> returnedAmount=cashBox.returnChange(amountToReturn);
      System.out.println("Change returned: "+ returnedAmount);
      return;
    }
    System.out.println("No change to return");

  }

}
