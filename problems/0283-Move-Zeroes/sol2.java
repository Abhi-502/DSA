// ==========================================================
// 283. Move Zeroes
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 3 ms (Beats 35%)
// Memory     : 47.4 MB (Beats 20%)
// Link       : https://leetcode.com/problems/move-zeroes/
// ==========================================================

class Solution {
    public void moveZeroes(int[] nums) {
     
      int count=0;
      for(int i=0;i<nums.length;i++){
        if(nums[i]!=0){
            int t=nums[count];
            nums[count]=nums[i];
            nums[i]=t;
            count++;
        }
      }
    }
}