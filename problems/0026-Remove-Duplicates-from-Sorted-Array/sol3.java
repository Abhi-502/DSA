// ==========================================================
// 26. Remove Duplicates from Sorted Array
// Difficulty : Easy
// Language   : Java
// Solution   : #3
// Runtime    : 1 ms (Beats 100%)
// Memory     : 45.9 MB (Beats 93%)
// Link       : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// ==========================================================

class Solution {
    public int removeDuplicates(int[] nums) {
      int uniq=1;
      for(int i=1;i<nums.length;i++){
        if(nums[i]!=nums[uniq-1]){
            nums[uniq]=nums[i];
            uniq++;
        }

      }return uniq;
    }
}