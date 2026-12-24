class Solution {
    private void helper(int index, List<Integer> curr, int[] nums, int n, List<List<Integer>> ans) {
        if(index == n) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        ans.add(new ArrayList<>(curr));
        for(int idx = index; idx < n; idx++) {
            if(idx > index && nums[idx] == nums[idx-1]) continue;
            curr.add(nums[idx]);
            helper(idx+1, curr, nums, n, ans);
            curr.remove(curr.size()-1);
        }        
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        helper(0, new ArrayList<>(), nums, n, ans);
        return ans;
    }
}