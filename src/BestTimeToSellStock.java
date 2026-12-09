public class BestTimeToSellStock {
    /* In this problem we use two pointer technique to find the
    days at which we can buy and sell the stock i pointer is the day which we
    buy the stock and j when we sell it but we use simple trick to find this day that is
    we can only buy a stock if in future its prices increase
    Time Complexity:O(N)
    Space
    */

    public int maxProfit(int[] prices) {
        int maxProfit=0;
        int i=0;
        for(int j=1;j<prices.length;j++){
            while(i<j && prices[i]>=prices[j]){
                i++;
            }
            maxProfit=Math.max(maxProfit,prices[j]-prices[i]);
        }
        return maxProfit;
    }
}
