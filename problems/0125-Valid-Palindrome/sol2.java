// ==========================================================
// 125. Valid Palindrome
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 15 ms (Beats 24%)
// Memory     : 45.7 MB (Beats 27%)
// Link       : https://leetcode.com/problems/valid-palindrome/
// ==========================================================

class Solution {
    public boolean isPalindrome(String s) {
       String str = s.replaceAll("[^a-zA-Z0-9]", "").trim().toLowerCase();
       int i=0,j=str.length()-1;
       //string r = str;
       while(i<j){
         if(str.charAt(i)!=str.charAt(j)) return false;
         i++;
         j--;
       }
       return true;
    }
}