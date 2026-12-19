import java.util.*;
public class Maze {
    // Main function - returns all paths
    public ArrayList<String> findPath(int[][] maze, int n) {
        ArrayList<String> ans = new ArrayList<>();
        boolean[][] visited = new boolean[n][n];
        // If start or end is blocked, no path
        if (maze[0][0] == 0 || maze[n - 1][n - 1] == 0) {
            return ans;
        }
        dfs(maze, n, 0, 0, "", visited, ans);
        return ans;
    }
    // DFS + Backtracking
    private void dfs(int[][] maze, int n, int i, int j,
                     String path, boolean[][] visited, ArrayList<String> ans) {
        // Base Case: Reached destination (n-1, n-1)
        if (i == n - 1 && j == n - 1) {
            ans.add(path);
            return;
        }
        // Mark visited
        visited[i][j] = true;
        // Try 4 directions in Lexicographical Order: D, L, R, U
        // 1. Down
        if (isSafe(maze, n, i + 1, j, visited)) {
            dfs(maze, n, i + 1, j, path + "D", visited, ans);
        }
        // 2. Left
        if (isSafe(maze, n, i, j - 1, visited)) {
            dfs(maze, n, i, j - 1, path + "L", visited, ans);
        }
        // 3. Right
        if (isSafe(maze, n, i, j + 1, visited)) {
            dfs(maze, n, i, j + 1, path + "R", visited, ans);
        }
        // 4. Up
        if (isSafe(maze, n, i - 1, j, visited)) {
            dfs(maze, n, i - 1, j, path + "U", visited, ans);
        }
        // Backtrack - unmark
        visited[i][j] = false;
    }
    private boolean isSafe(int[][] maze, int n, int i, int j, boolean[][] visited) {
        return i >= 0 && i < n && j >= 0 && j < n
                && maze[i][j] == 1
                && !visited[i][j];
    }
    public static void main(String[] args) {
        Maze sol = new Maze();
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {1, 1, 0, 0},
            {0, 1, 1, 1}
        };
        System.out.println(sol.findPath(maze, 4));
    }
}
