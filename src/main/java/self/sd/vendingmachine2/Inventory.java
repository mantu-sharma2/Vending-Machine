package self.sd.vendingmachine2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * In-memory stock tracking for vending machine items.
 * Singleton to represent a single inventory store.
 */
public final class Inventory {
  private static Inventory instance = null;
  private final Map<String, Item> itemMap = new HashMap<>();

  private Inventory() {
    defaultStock();
  }

  public static Inventory getInstance() {
    if (instance == null) {
      instance = new Inventory();
    }
    return instance;
  }

  /**
   * Pre-populates inventory with a default assortment.
   */
  public void defaultStock() {
    itemMap.put("A1", new Item("A1", "Coke", 25, 5));
    itemMap.put("A2", new Item("A2", "Pepsi", 35, 5));
  }

  /**
   * Returns an unmodifiable view of the inventory map.
   */
  public Map<String, Item> getItems() {
    return Collections.unmodifiableMap(itemMap);
  }

  /**
   * Increases stock for an existing item code.
   *
   * @param itemCode code to restock
   * @param quantity positive quantity to add
   * @return true if restock succeeded; false if item missing or quantity invalid
   */
  public boolean restock(String itemCode, int quantity) {
    if (quantity <= 0) {
      System.out.println("Quantity must be positive");
      return false;
    }
    Item item = itemMap.get(itemCode);
    if (item == null) {
      System.out.println("Item code not found");
      return false;
    }
    item.setQuantity(item.getQuantity() + quantity);
    return true;
  }

  /**
   * Decrements stock by one for the specified code if available.
   *
   * @return true if decremented; false if item missing or out of stock
   */
  public boolean decrementOne(String itemCode) {
    Item item = itemMap.get(itemCode);
    if (item == null || item.getQuantity() <= 0) {
      return false;
    }
    item.setQuantity(item.getQuantity() - 1);
    return true;
  }

  public Item getItem(String itemCode) {
    return itemMap.get(itemCode);
  }
}
