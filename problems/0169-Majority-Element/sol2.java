// ==========================================================
// 169. Majority Element
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 2 ms (Beats 96%)
// Memory     : 62.7 MB (Beats 49%)
// Link       : https://leetcode.com/problems/majority-element/
// ==========================================================

class Solution {
    public int majorityElement(int[] nums) {
        int cand=0,bal=0;
        for(int val:nums){
            if(bal == 0) cand = val;
            if(val == cand) bal++;
            else bal--;
        }
        return cand;
    }
}