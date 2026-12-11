class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int lastPos = 0;
        int lastNeg = 1;
        for(int i = 0; i < n; i++) {
            if(nums[i] > 0) {
                ans[lastPos] = nums[i];
                lastPos += 2; 
            } else {
                ans[lastNeg] = nums[i];
                lastNeg += 2;
            }
        }
        return ans;
    }
}