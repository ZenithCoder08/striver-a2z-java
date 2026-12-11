import java.util.Arrays;

/**
 * Problem: Sort Colors (LeetCode 75)
 * Pattern: Three Pointers (Dutch National Flag Algorithm)
 * Bottleneck Fixed: Replaces O(N^2) Selection Sort with a single O(N) pass using fixed value bounds (0, 1, 2).
 * Complexity: Time O(N) | Space O(1)
 */

public class LC_0075_SortColours {
    public static void sortColours(int[] nums){
        int low = 0;
        int mid = 0;
        int high = nums.length-1;

        while (mid<=high) {
            if(nums[mid] == 0){
                swap(nums,low,mid);
                low++ ;
                mid++ ;
            }
            else if (nums[mid] == 1) {
                mid++ ;    
            }
            else{
                swap(nums,high,mid);
                high-- ;
            }
        }
    }

    private static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args){
        int[] data = {2,0,2,1,1,0};
        sortColours(data);
        System.out.println(Arrays.toString(data));
    }
}
