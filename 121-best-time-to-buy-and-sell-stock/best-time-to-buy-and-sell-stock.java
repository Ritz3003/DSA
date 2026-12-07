class Solution {
    public int maxProfit(int[] prices) {

        int min_cp = prices[0];
        int max = 0;

        for(int i = 1;i<prices.length;i++){
            int current_profit = prices[i] - min_cp;
            max = Math.max(current_profit,max);
            min_cp = Math.min(prices[i],min_cp);
        }
        
        return max;
    }
}