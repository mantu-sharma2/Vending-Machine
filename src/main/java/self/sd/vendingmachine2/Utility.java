package self.sd.vendingmachine2;

import java.util.Map;

public class Utility {
  /**
   * Converts a map of denomination string value to count into a total amount.
   * Example: {"10": 3, "5": 2} => 40
   */
  public static int simplifyAmount(Map<String,Integer> cashMap){
    int total=0;
    for(Map.Entry<String,Integer> entry: cashMap.entrySet()){
      total+= Integer.parseInt(entry.getKey())*entry.getValue();
    }
    return total;
  }
}
