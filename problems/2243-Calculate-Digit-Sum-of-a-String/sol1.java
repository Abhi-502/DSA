// ==========================================================
// 2243. Calculate Digit Sum of a String
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 4 ms (Beats 15%)
// Memory     : 42.5 MB (Beats 78%)
// Link       : https://leetcode.com/problems/calculate-digit-sum-of-a-string/
// ==========================================================

class Solution {
    public String digitSum(String s, int k) {
        while(s.length()>k){
            String res="";
            for(int i=0;i<s.length();i+=k){
                int sum=0;
                for(int j=i;j<Math.min(i+k,s.length());j++){
                sum+=s.charAt(j)-'0';
                }
                res+=sum;
            }
        s=res;
        }
    return s;
    }
}