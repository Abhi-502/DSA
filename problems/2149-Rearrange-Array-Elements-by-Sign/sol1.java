// ==========================================================
// 2149. Rearrange Array Elements by Sign
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 6 ms (Beats 19%)
// Memory     : 171.8 MB (Beats 95%)
// Link       : https://leetcode.com/problems/rearrange-array-elements-by-sign/
// ==========================================================

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int arr1[]=new int[nums.length/2];
        int arr2[]=new int[nums.length/2];
        int c1=0,c2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0)arr1[c1++]=nums[i];
            else arr2[c2++]=nums[i];
        }
        c1=0;c2=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0)nums[i]=arr2[c1++];
            else nums[i]=arr1[c2++];
        }
       return nums;
    }
}