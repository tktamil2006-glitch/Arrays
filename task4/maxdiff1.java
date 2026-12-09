public class maxdiff1 {
    public static void main(String[] args) {
        int[] arr = {7, 2, 5, 1, 8, 3, 9};
        int minPrice = arr[0];
        int maxProfit = 0;
        int buy = 0, sell = 0, minIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buy = minIndex;
                sell = i;
            }

            if (arr[i] < minPrice) {
                minPrice = arr[i];
                minIndex = i;
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + arr[buy]);
        System.out.println("Sell Price: " + arr[sell]);
    }
}
