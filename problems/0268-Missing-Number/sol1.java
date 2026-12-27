// ==========================================================
// 268. Missing Number
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 46.8 MB (Beats 46%)
// Link       : https://leetcode.com/problems/missing-number/
// ==========================================================

class Solution {
    public int missingNumber(int[] nums) {
       int sum=0;
       for(int n:nums){
        sum +=n;
       }
       int len=nums.length; 
       return (len*(len+1))/2 -sum;
    }
}