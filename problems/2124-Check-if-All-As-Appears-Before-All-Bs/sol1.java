// ==========================================================
// 2124. Check if All A's Appears Before All B's
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 55%)
// Memory     : 42.3 MB (Beats 69%)
// Link       : https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
// ==========================================================

class Solution {
    public boolean checkString(String s) {
      int i=0,j=s.length()-1;
      int fa=0,fb=0;
      while(i<s.length() && j>=0) {
        if(s.charAt(i)=='a'){
            i++;
            fa=1;
        }else{
            fa=0;
        }
        if(s.charAt(j)=='b'){
            j--;
            fb=1;
        }else{
            fb=0;
        }
        if(i<j && fa==0 && fb==0){
            return false;
        }   
        else if(i>j || i==0 && j==0)return true;
      }
     return false;
    }
}