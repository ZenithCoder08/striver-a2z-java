import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Two Sum(LeetCode 1)
 * Pattern: HashMap(Complement LookUp)
 * Bottleneck Fixed: Replaces O(N) inner loop with O(1) hashmap lookup.
 * Complexity : Time O(N) | Space O(N)
 */

public static int[] TwoSum(int[] nums,int target){
    Map<Integer,Integer> map = new HashMap<>();
    for(int i=0;i<nums.length;i++){
       int compliment = target - nums[i];

    if(map.containsKey(compliment)){
        return new int[] { map.get (compliment),i};
    }
    map.put(nums[i], i);
    }

    return new int[] {};
}

public static void main(String[] args){
    int[] result = TwoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println(Arrays.toString(result));
}