class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int  last = nums[0];
        int lastIndex = 1;
        for(int i = 1; i < n; i++) {
            if(nums[i] == last) continue;
            else {
                nums[lastIndex] = nums[i];
                last = nums[i];
                lastIndex++;
            }
        }
        return lastIndex;
    }
}