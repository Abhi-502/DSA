// ==========================================================
// 2149. Rearrange Array Elements by Sign
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 3 ms (Beats 100%)
// Memory     : 175 MB (Beats 55%)
// Link       : https://leetcode.com/problems/rearrange-array-elements-by-sign/
// ==========================================================

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int arr[]=new int[nums.length];
        int e=0,o=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                arr[o]=nums[i];
                o+=2;
            }else{
                arr[e]=nums[i];
                e+=2;
            }
        }
       return arr;
    }
}