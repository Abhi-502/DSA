// ==========================================================
// 152. Maximum Product Subarray
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 2 ms (Beats 86%)
// Memory     : 47.1 MB (Beats 6%)
// Link       : https://leetcode.com/problems/maximum-product-subarray/
// ==========================================================

class Solution {
    public int maxProduct(int[] nums) {
     long cmax=nums[0],cmin=nums[0],max=nums[0];
     for(int i=1;i<nums.length;i++){
        long val= nums[i];
        long prevmax=cmax;
        long prevmin=cmin;
        cmax=Math.max(val,Math.max(prevmax*val,prevmin*val));
        cmin=Math.min(val,Math.min(prevmax*val,prevmin*val));
        if(cmax>max)max=cmax;
     }      
     return (int)max;  
    }
}