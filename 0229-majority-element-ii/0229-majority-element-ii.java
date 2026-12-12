class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;
        int el1 = -1;
        int el2 = -1;
        int count1 = 0;
        int count2 = 0;
        for(int i = 0; i < n; i++) {
            if(count1 == 0 && el2 != nums[i]) {
                el1 = nums[i];
                count1 = 1;
            } else if(count2 == 0 && nums[i] != el1) {
                count2 = 1; 
                el2 = nums[i];
            }  else if(nums[i] == el1) {
                count1++;
            } else if(nums[i] == el2) {
                count2++;
            } else {
                count1--;
                count2--;
            }
        }
        int cnt1 = 0, cnt2 = 0;
        for(int i = 0; i < n; i++) {
            if(nums[i] == el1) cnt1++;
            if(nums[i] == el2) cnt2++;
        }
        if(cnt1 > n/3) ans.add(el1);
        if(cnt2 > n/3 && el2 != el1) ans.add(el2);
        return ans; 
    }
}