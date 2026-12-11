/**
 * Problem: Maximum Subarray (LeetCode 53)
 * Pattern: Kadane's Algorithm (Running Prefix Reset)
 * Bottleneck Fixed: Replaces O(N^2) subarray checks with a single O(N) pass by dropping negative prefix sums.
 * Edge Case: Initialize maxSum = nums[0] (not 0) and update maxSum BEFORE resetting negative currentSum so all-negative arrays work.
 * Complexity: Time O(N) | Space O(1)
 */

public class LC_0053_MaxSubArray {
   public static int maxSum(int[] nums){
    int cur = 0;
    int max = Integer.MIN_VALUE;
    for(int i=0;i<nums.length;i++){
       cur = cur + nums[i];
       max = Math.max(cur,max);
       if(cur<0){
        cur = 0;
       }  
    }
    return max;
   }
   
   public static void main(String[] args){
     int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
     System.out.println(maxSum(nums));
   }
}
