class Solution {
    private void helper(int index, int sum, List<Integer> curr, List<List<Integer>> ans, int[] candidates, int n, int target) {
         if(sum == target) {
            ans.add(new ArrayList<>(curr));
            return;
         }   
        if(sum > target || index == n) return;
        for(int idx = index; idx < n; idx++) {
            if(idx > index && candidates[idx] == candidates[idx-1]) continue;
            curr.add(candidates[idx]);
            helper(idx+1, sum + candidates[idx], curr, ans, candidates, n, target);
            curr.remove(curr.size()-1);    
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
         int n = candidates.length;
         Arrays.sort(candidates);
         List<List<Integer>> ans = new ArrayList<>();
         helper(0, 0, new ArrayList<>(), ans, candidates, n, target);
         return ans;      
    }
}