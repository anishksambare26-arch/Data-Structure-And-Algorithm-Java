public class Word {
    // Main function to check if word exists
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (dfs(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    private boolean dfs(char[][] board, String word, int i, int j, int index) {
        // Base Case 1: All characters matched
        if (index == word.length()) {
            return true;
        }
        // Base Case 2: Out of bounds or char mismatch
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length 
            || board[i][j] != word.charAt(index)) {
            return false;
        }
        // Mark visited - temporarily change char
        char temp = board[i][j];
        board[i][j] = '#'; // visited
        // Try 4 directions: Up, Down, Left, Right
        boolean found = dfs(board, word, i + 1, j, index + 1)
                     || dfs(board, word, i - 1, j, index + 1)
                     || dfs(board, word, i, j + 1, index + 1)
                     || dfs(board, word, i, j - 1, index + 1);
        // Backtrack - restore original char
        board[i][j] = temp;
        return found;
    }
    public static void main(String[] args) {
        Word ws = new Word();
        char[][] board = {
            {'A','B','C','E'},
            {'S','F','C','S'},
            {'A','D','E','E'}
        };
        System.out.println(ws.exist(board, "ABCCED")); // true
        System.out.println(ws.exist(board, "SEE"));     // true
        System.out.println(ws.exist(board, "ABCB"));    // false
    }
}
