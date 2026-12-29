// ==========================================================
// 48. Rotate Image
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 43.1 MB (Beats 67%)
// Link       : https://leetcode.com/problems/rotate-image/
// ==========================================================

class Solution {
    public void rotate(int[][] matrix) {
        int l,r;
       for(int i=0;i<matrix.length;i++){
          l=i;
          r=0;
          while(r<=i){
            int t=matrix[l][r];
            matrix[l][r]=matrix[r][l];
            matrix[r][l]=t;
            r++;
          }
       }
       for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix.length/2;j++){
            int t=matrix[i][j];
            matrix[i][j]=matrix[i][matrix[0].length-1-j];
            matrix[i][matrix[0].length-1-j]=t;
        }
       } 
       
        
        
       
    }
}