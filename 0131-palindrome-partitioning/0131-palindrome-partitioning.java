class Solution {
    private boolean isPalindrome(String s) {
        int left = 0;
        int right  = s.length()-1;
        while(left <= right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    private void helper(int index, List<String> temp, String s, List<List<String>> ans) {
        if(index == s.length()) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int idx = index; idx < s.length(); idx++) {
            if(isPalindrome(s.substring(index, idx+1))) {
                temp.add(s.substring(index, idx+1));
                helper(idx+1, temp, s, ans);
                temp.remove(temp.size()-1);       
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        helper(0, new ArrayList<>(), s, ans);
        return ans;
    }
}