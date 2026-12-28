// ==========================================================
// 268. Missing Number
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 0 ms (Beats 100%)
// Memory     : 46.8 MB (Beats 63%)
// Link       : https://leetcode.com/problems/missing-number/
// ==========================================================

class Solution {
    public int missingNumber(int[] nums) {
       int sum=0;
       for(int i=0;i<nums.length;i++){
         sum+=nums[i];
       }
       int n=nums.length;
       return n*(n+1)/2 - sum;

    }
}