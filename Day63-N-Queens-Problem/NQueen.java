import java.util.*;
public class NQueens {

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];

        // Fill board with '.'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        dfs(board, 0, ans);
        return ans;
    }
    private void dfs(char[][] board, int row, List<List<String>> ans) {
        int n = board.length;
        // Base Case: All queens placed
        if (row == n) {
            ans.add(construct(board));
            return;
        }
        // Try placing queen in every column of this row
        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q'; // Place
                dfs(board, row + 1, ans); // Next row
                board[row][col] = '.'; // Backtrack - Remove
            }
        }
    }

    // Check if queen can be placed at (row, col)
    private boolean isSafe(char[][] board, int row, int col) {
        int n = board.length;
        // 1. Check column - up
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }
        // 2. Check upper-left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }
        // 3. Check upper-right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }
        return true;
    }
    // Convert board to List<String>
    private List<String> construct(char[][] board) {
        List<String> res = new ArrayList<>();
        for (char[] row : board) {
            res.add(new String(row));
        }
        return res;
    }
    public static void main(String[] args) {
        NQueens sol = new NQueens();
        List<List<String>> ans = sol.solveNQueens(4);
        System.out.println("Total Solutions: " + ans.size());
        for (List<String> board : ans) {
            for (String row : board) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}
