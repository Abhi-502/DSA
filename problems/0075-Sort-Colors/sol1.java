// ==========================================================
// 75. Sort Colors
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 43 MB (Beats 53%)
// Link       : https://leetcode.com/problems/sort-colors/
// ==========================================================

class Solution {
    public void sortColors(int[] nums) {
        int c1=0,c2=0,c3=0;
        for(int n:nums){
            if(n==1) c1++;
            else if(n==2) c2++;
            else if(n==0) c3++;
        }
        for(int i=0;i<nums.length;i++){
            if(c3-- >0){
                nums[i]=0;
            }else if(c1-- > 0){
                nums[i]=1;
            }else if(c2-- > 0){
                nums[i]=2;
            }
        }
    }
}