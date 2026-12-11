class Solution {
    private void generateRow(int i, List<List<Integer>> list) {
        int ans = 1;
        List<Integer> temp = new ArrayList<>();
        temp.add(ans);
        for(int j = 1; j < i; j++) {
            ans = ans * (i-j);
            ans= ans / j;
            temp.add(ans);
        }
        list.add(new ArrayList<>(temp));
        return;
    }
    public List<List<Integer>> generate(int numRows) {
       List<List<Integer>> ans = new ArrayList<>();
       List<Integer> temp = new ArrayList<>();
       temp.add(1);
       ans.add(new ArrayList<>(temp));
       if(numRows == 1) {
        return ans;
       }
       for(int i = 2; i <= numRows; i++) {
          generateRow(i, ans);
       }
       return ans;
    }
}