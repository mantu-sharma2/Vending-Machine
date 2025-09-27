package self.sd.vendingmachine2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationTests {

  @Test
  void changeIsCalculatedGreedily() {
    CashBox cashBox = CashBox.getInstance();
    assertEquals(2, cashBox.returnChange(200).get(Denomination.HUNDRED.name()));
    assertEquals(1, cashBox.returnChange(57).get(Denomination.FIFTY.name()));
  }

  @Test
  void inventoryRestockAndDecrement() {
    Inventory inventory = Inventory.getInstance();
    assertTrue(inventory.restock("A1", 3));
    int before = inventory.getItem("A1").getQuantity();
    assertTrue(inventory.decrementOne("A1"));
    assertEquals(before - 1, inventory.getItem("A1").getQuantity());
  }
}
