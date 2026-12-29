// ==========================================================
// 54. Spiral Matrix
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.2 MB (Beats 93%)
// Link       : https://leetcode.com/problems/spiral-matrix/
// ==========================================================

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ls=new ArrayList<>();
        if (matrix.length == 0 || matrix[0].length == 0) {
            return new ArrayList<>();
        }
 
        int t=0,b=matrix.length-1,l=0,r=matrix[0].length-1;
        while(t<=b && l<=r){
            for(int col=l;col<=r;col++){
                ls.add(matrix[t][col]);
            }
            t++;
            for(int row=t;row<=b;row++){
                ls.add(matrix[row][r]);
            }
            r--;
            if(t<=b){
                for(int col=r;col>=l;col--){
                    ls.add(matrix[b][col]);
                    
                }
                b--;
            }
            if(l<=r){
                for(int row=b;row>=t;row--){
                    ls.add(matrix[row][l]);
                }
                l++;
            }
        }
        return ls;
    }
}