import java.util.*;

// LeetCode 1 - Two Sum
// Difficulty: Easy
// Time Complexity: O(n)
// Space Complexity: O(n)
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            int comp = target - nums[i];

            if(map.containsKey(comp)){
                return new int[]{map.get(comp), i};
            }

            map.put(nums[i], i);
        }
    return new int[2];
}}

// brute force solution O(n^2)
// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         int[] result = new int[2];
//         for(int i=0; i<nums.length-1; i++){
//             for(int j=i+1; j<nums.length;j++){
//                 if(nums[i] + nums[j] == target){
//                         result[0] = i;
//                         result[1] = j;
//                         return result;
//                 }
//             }
//         }
//         return result;
//     }
// }
