// ==========================================================
// 152. Maximum Product Subarray
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 301 ms (Beats 5%)
// Memory     : 46.7 MB (Beats 67%)
// Link       : https://leetcode.com/problems/maximum-product-subarray/
// ==========================================================

class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0];
        for(int i=0;i<nums.length;i++){
            int curr =1;
            for(int j=i;j<nums.length;j++)
            {
                curr *= nums[j];
                 max = Math.max(max,curr);
            }
        }
        return max;
    }
}