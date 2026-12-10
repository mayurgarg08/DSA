class Solution {
    public void rotate(int[] nums, int k) {
          int n = nums.length;
          k = k % n;
          int[] rotated = new int[n];
          for(int i = 0; i < k; i++) {
            rotated[i] = nums[n-k+i]; 
          }
          for(int i = 0; i < n-k; i++) {
            rotated[i+k] = nums[i];
          }
          for(int i = 0; i < n; i++) {
            nums[i] = rotated[i];
          }
          
    }
}