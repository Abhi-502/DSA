// ==========================================================
// 26. Remove Duplicates from Sorted Array
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 4%)
// Memory     : 46.5 MB (Beats 10%)
// Link       : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// ==========================================================

class Solution {
    public int removeDuplicates(int[] nums) {
       Map<Integer,Integer> mp=new LinkedHashMap<>();
       for(int num:nums){
         mp.put(num,mp.getOrDefault(num,0)+1);
                

       } 
       int i=0;
       for(int num:mp.keySet()){
    //System.out.println(num);
         nums[i++]=num;
       }
      
       return mp.size();
    }
}