package self.sd.vendingmachine2;

/**
 * Represents a product in the vending machine catalog.
 */

public class Item {
  private String itemCode;
  private String itemName;
  private int price;
  private int quantity;
  public Item(String itemCode, String itemName, int price, int quantity) {
    this.itemCode = itemCode;
    this.itemName = itemName;
    this.price = price;
    this.quantity = quantity;
  }
  public String getItemCode() {
    return itemCode;
  }
  public String getItemName() {
    return itemName;
  }
  public int getPrice() {
    return price;
  }
  public int getQuantity() {
    return quantity;
  }
  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }
}
