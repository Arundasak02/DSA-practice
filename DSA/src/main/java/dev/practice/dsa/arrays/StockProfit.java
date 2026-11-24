package dev.practice.dsa.arrays;

/*
 * D07 — Best single stock trade
 * Nonnegative prices; buy before selling at most once. Return maximum long profit, or 0 if no profitable trade. Empty allowed. O(n) time/O(1) space.
 * Inputs are non-null; do not mutate them unless explicitly allowed.
 * General DSA foundation; not a claim about any company interview.
 * Run: ./mvnw -Dtest=StockProfitTest test
 */
public class StockProfit {


  public long maximumBrute(int[] prices) {
    int maxProfit= 0;
    for (int i=0;i< prices.length;i++)
    {
       int buy=prices[i];
       int profit=0;
       for(int j=i+1;j<prices.length;j++)
       {
         int sell=prices[j];
         profit= sell-buy;
         maxProfit=Math.max(profit,maxProfit);
       }
    }
    return maxProfit;
  }

  public long maximum(int[] prices) {
    int maxProfit= 0;
    int lowest =Integer.MAX_VALUE;
    for (int i=0;i< prices.length;i++)
    {
    lowest =  Math.min(lowest,prices[i]);
    maxProfit=Math.max(maxProfit,prices[i]-lowest);

    }
    return maxProfit;
  }
}
