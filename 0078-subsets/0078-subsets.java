class Solution {
    public void helper(int index, List<Integer> curr, int[] nums, int n, List<List<Integer>> ans) {
        if(index == n) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[index]);
        helper(index+1, curr, nums, n, ans);
        curr.remove(curr.size()-1);
        helper(index+1, curr, nums, n, ans);

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        helper(0, new ArrayList<>(), nums, n, ans);
        return ans;
    }
}