class Solution {
    public int majorityElement(int[] nums) {
       int n = nums.length;
       int el = -1;
       int count = 0;
       for(int i = 0; i < n; i++) {
        if(count == 0) {
            el = nums[i];
            count++;
        } else if(nums[i] == el) count++;
        else {
            count--;
        }
       }
       int count2 = 0;
       for(int i = 0; i < n; i++) {
            if(nums[i] == el) {
                count2++;
            }
       }
       if(count2 > n/2) return el;
       return -1;
    }
}