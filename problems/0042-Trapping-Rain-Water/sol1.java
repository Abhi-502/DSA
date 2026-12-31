// ==========================================================
// 42. Trapping Rain Water
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 48.3 MB (Beats 14%)
// Link       : https://leetcode.com/problems/trapping-rain-water/
// ==========================================================

class Solution {
    public int trap(int[] nums) {
        int leftarr[]=new int[nums.length];
        int rightarr[]=new int[nums.length];
        int totalwater=0;
        leftarr[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            leftarr[i]=Math.max(leftarr[i-1], nums[i]);
        }
        rightarr[nums.length-1]=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--){
            rightarr[i]=Math.max(rightarr[i+1], nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            totalwater += Math.min(leftarr[i],rightarr[i])- nums[i];
        }
        return totalwater;
    }
}