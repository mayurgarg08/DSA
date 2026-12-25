class Solution {
    private boolean helper(int i, int j, char[][] board, int n, int m, int idx, String word) {
         if(idx == word.length()) {
            return true;
         }
         if(i < 0 || i >= n || j < 0 || j >= m) return false;
         if(board[i][j] != word.charAt(idx)) return false;

         char ch = board[i][j];
         board[i][j] = '#';

         boolean found = helper(i+1, j, board, n, m, idx+1, word) || helper(i-1, j, board, n, m, idx+1, word) || helper(i, j+1, board, n, m, idx+1, word) || helper(i, j-1, board, n, m, idx+1, word);
         board[i][j] = ch;
         return found; 
    }
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(helper(i, j, board, n, m, 0, word)) return true;
            }
        }   
        return false;
    }
}