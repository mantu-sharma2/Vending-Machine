package self.sd.vendingmachine2;

import java.util.HashMap;
import java.util.Map;

/**
 * Simple console runner to demonstrate the vending machine LLD without Spring Boot.
 */
public class Application {

  public static void main(String[] args) {
    VendingMachineService vendingMachineService = new VendingMachineService();

    Map<String, Integer> insertedCash = new HashMap<>();
    insertedCash.put("10", 5); // 5 coins of 10 = 50
    insertedCash.put("50", 0);

    String selectedItemCode = "A1";

    boolean isValidTransaction = vendingMachineService.isAvailable(selectedItemCode) &&
        vendingMachineService.isSufficientBalance(selectedItemCode, insertedCash);

    if (isValidTransaction) {
      vendingMachineService.makeTransaction(selectedItemCode, insertedCash);
      Item item = Inventory.getInstance().getItem(selectedItemCode);
      System.out.println("Please collect your item " + selectedItemCode + "(" + item.getItemName() + ")");
    } else {
      System.out.println("Transaction failed due to not available or insufficient balance");
    }
  }
}

