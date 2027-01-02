class Solution {
    public int jump(int[] nums) {
      int n = nums.length;
      if(n == 1) return 0;
      int steps = 0;
      int maxReach = 0;
      int reach = 0;
      for(int i = 0; i < n-1; i++) {
          maxReach = Math.max(maxReach, i+nums[i]);
          if(i == reach) {
             steps++;
             reach = maxReach;
          }
      }
      return steps;
    }
}