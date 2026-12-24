class Solution {
    private void helper(int index, int sum, List<Integer> curr, int[] candidates, List<List<Integer>> ans, int target, int n) {
         if(sum > target) return;
        if(index == n) {
            if(sum == target) ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(candidates[index]);
        helper(index, sum + candidates[index], curr, candidates, ans, target, n);
        curr.remove(curr.size()-1);
        helper(index+1, sum, curr, candidates, ans, target, n);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
          List<List<Integer>> ans = new ArrayList<>();
          int n = candidates.length;
          helper(0, 0, new ArrayList<>(), candidates, ans, target, n);
          return ans;            
    }
}