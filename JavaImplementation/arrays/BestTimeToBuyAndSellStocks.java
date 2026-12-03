package JavaImplementation.arrays;

public class BestTimeToBuyAndSellStocks {
    public static void main(String[] args)
    {
        int[] prices = new int[] { 7, 1, 5, 3, 6, 4 };
        
        int maximumProfit = 0;
        int minimumPrice = Integer.MAX_VALUE;
        for (int price : prices)
        {
            minimumPrice = price < minimumPrice ? price : minimumPrice;

            if (price - minimumPrice > maximumProfit) {
                maximumProfit = price - minimumPrice;
            }
        }
        
        System.out.println("The maximum profit is : " + maximumProfit);
    }
}
