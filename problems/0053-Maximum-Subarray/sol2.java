// ==========================================================
// 53. Maximum Subarray
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 1 ms (Beats 100%)
// Memory     : 76.6 MB (Beats 62%)
// Link       : https://leetcode.com/problems/maximum-subarray/
// ==========================================================

class Solution {
    public int maxSubArray(int[] nums) {
     int curr=nums[0], max=nums[0];
     for(int i=1;i<nums.length;i++){
        curr=Math.max(nums[i],nums[i]+curr);
        max= Math.max(curr,max);
     }   
     return max;
    }
}