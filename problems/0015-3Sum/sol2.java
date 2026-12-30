// ==========================================================
// 15. 3Sum
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 1530 ms (Beats 5%)
// Memory     : 55.8 MB (Beats 96%)
// Link       : https://leetcode.com/problems/3sum/
// ==========================================================

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> ans= new HashSet<>();
        for(int i=0;i<nums.length;i++){
            //int sum +=nums[i];
            Set<Long> l= new HashSet<>();
            for(int j=i+1;j<nums.length;j++){
                if(i==j) continue;
                long temp= -(nums[i]+nums[j]);
                if(l.contains(temp)){
                    List<Integer> ls=new ArrayList<>();
                    ls.add(nums[i]);
                    ls.add(nums[j]);
                    ls.add((int)temp);
                    Collections.sort(ls);
                    ans.add(ls);
                }
                l.add((long)nums[j]);
            }
        }
        return new ArrayList<>(ans);
        
    }
}