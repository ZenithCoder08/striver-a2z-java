/**
 * Problem: Best Time to Buy and Sell Stock (LeetCode 121)
 * Pattern: Single-Pass Min/Max Tracking (Greedy)
 * Bottleneck Fixed: Replaces O(N^2) nested buy-sell pair checks with a single O(N) pass by tracking the lowest price seen so far.
 * Edge Case: Prices strictly decreasing (e.g., [7, 6, 4, 3, 1]) or single-day array -> initialize maxProfit = 0 so it returns 0 instead of a negative loss.
 * Complexity: Time O(N) | Space O(1)
 */

public class LC_0121_BestTime {
    public static int bestTime(int[] price){
        int BP = Integer.MAX_VALUE;
        int max = 0;
        for(int i=0;i<price.length;i++){
            if(price[i]>BP){
                int profit = price[i]-BP;
                max = Math.max(profit,max);
            }
            else{
                BP = price[i];
            }
        }
        return max;
    }

    public static void main(String[] args){
        int[] price = {7,1,5,3,6,4};
        System.out.println(bestTime(price));
    }
}
