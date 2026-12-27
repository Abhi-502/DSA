// ==========================================================
// 2567. Minimum Score by Changing Two Elements
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 18 ms (Beats 89%)
// Memory     : 59.4 MB (Beats 47%)
// Link       : https://leetcode.com/problems/minimum-score-by-changing-two-elements/
// ==========================================================

class Solution {
    public int minimizeSum(int[] nums) {
      Arrays.sort(nums);
        int num1=nums[nums.length-3]-nums[0];
        int num2=nums[nums.length-2]-nums[1];
        int num3=nums[nums.length-1]-nums[2];

      return Math.min(num1,Math.min(num2,num3));
    }
}