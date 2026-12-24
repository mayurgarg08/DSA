class Solution {
    private void helper(int index, String digits, StringBuilder temp, String[] map, List<String> ans) {
        if(index == digits.length()) {
            ans.add(temp.toString());
            return;
        }
        String letters = map[digits.charAt(index)-'0'];
        for(int i = 0; i < letters.length(); i++) {
            temp.append(letters.charAt(i));
            helper(index+1, digits, temp, map, ans);
            temp.deleteCharAt(temp.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
      int n = digits.length();
      List<String> ans = new ArrayList<>();
      if(digits.length() == 0) return ans;
      String[] map = {
            "",
            "",
            "abc",
            "def",
            "ghi",
            "jkl",
            "mno",
            "pqrs",
            "tuv",
            "wxyz",
        };
        helper(0, digits, new StringBuilder(), map, ans);
        return ans;
    }
}