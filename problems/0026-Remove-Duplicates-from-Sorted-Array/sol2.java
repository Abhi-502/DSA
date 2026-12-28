// ==========================================================
// 26. Remove Duplicates from Sorted Array
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 4 ms (Beats 6%)
// Memory     : 46.1 MB (Beats 59%)
// Link       : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// ==========================================================

class Solution {
    public int removeDuplicates(int[] nums) {
       Set<Integer> s=new LinkedHashSet<>();
       for(int n:nums){
        s.add(n);
       }
       int i=0;
       for(int num:s){
        nums[i++]=num;
       }
       return s.size();
    }
}