// ==========================================================
// 169. Majority Element
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 16 ms (Beats 25%)
// Memory     : 54.8 MB (Beats 89%)
// Link       : https://leetcode.com/problems/majority-element/
// ==========================================================

class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int num:nums){
            mp.put(num,mp.getOrDefault(num,0)+1);
        }
        for(int n:mp.keySet()){
            if(mp.get(n) > Math.round(nums.length/2)){
                return n;
            }
        }
        return 0;
    }
}