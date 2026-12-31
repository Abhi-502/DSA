// ==========================================================
// 42. Trapping Rain Water
// Difficulty : Hard
// Language   : Java
// Solution   : #2
// Runtime    : 2 ms (Beats 10%)
// Memory     : 47.7 MB (Beats 31%)
// Link       : https://leetcode.com/problems/trapping-rain-water/
// ==========================================================

class Solution {
    public int trap(int[] height) {
       int totalwater=0;
       int left=0,right=height.length-1;
       int leftmax=0,rightmax=0;
       while(left<right){
          if(height[right] <= height[left]){
              rightmax=Math.max(rightmax,height[right]);
              totalwater += rightmax-height[right];
              right--;  
          }else{
            leftmax=Math.max(leftmax,height[left]);
              totalwater += leftmax-height[left];
              left++; 
          }
       }
        return totalwater;
    }
}