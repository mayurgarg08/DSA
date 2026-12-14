class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int start = 0;
        int end = n-1;
        int lowest = Integer.MAX_VALUE;
        while(start <= end) {
            int mid = start + (end - start) / 2;
            if(nums[start] <= nums[mid]) {
                lowest = Math.min(nums[start], lowest);
                start = mid + 1;
            } else {
                lowest = Math.min(lowest, nums[mid]);
                end = mid-1;
            }
        }

        return lowest;
    }
}