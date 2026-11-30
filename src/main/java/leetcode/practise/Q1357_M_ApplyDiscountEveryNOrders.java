package leetcode.practise;

import java.util.HashMap;
import java.util.Map;

public class Q1357_M_ApplyDiscountEveryNOrders {

  class Cashier { // 125ms, beats 50.56%
    private int counter;
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> productIdPriceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
      this.counter = 0;
      this.n = n;
      this.discount = discount;
      this.productIdPriceMap = new HashMap<>();

      for (int i = 0; i < products.length; i++) productIdPriceMap.put(products[i], prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
      counter++;
      double bill = 0.0;
      for (int i = 0; i < product.length; i++)
        bill += productIdPriceMap.get(product[i]) * amount[i];
      if (counter == n) {
        bill *= (100 - discount) / 100.0;
        counter = 0;
      }
      return bill;
    }
  }
}
