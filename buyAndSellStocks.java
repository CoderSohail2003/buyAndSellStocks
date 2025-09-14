public class buyAndSellStocks {
    public static int buySellStocks(int prices[]){
        // we know that our buyPrice should be the lowest among all
        // and sellingPrice should be the highest
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        // lop to count maxProfit
        for(int i=0; i<prices.length; i++){
            if(buyPrice < prices[i]) {
                int profit = prices[i] - buyPrice ;
                maxProfit = Math.max(profit, maxProfit);

            } else {
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }







    public static void main(String[] args) {
        int prices[] = {7, 1, 5, 3, 6, 4};
        System.out.println(buySellStocks(prices));
    }
    
}
