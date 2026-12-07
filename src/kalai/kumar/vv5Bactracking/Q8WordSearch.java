package kalai.kumar.vv5Bactracking;
//https://leetcode.com/problems/word-search/
public class Q8WordSearch {
    public static void main(String[] args) {
                char[][] board = {
                        {'A','B','C','E'},
                        {'S','F','C','S'},
                        {'A','D','E','E'}
                };

                System.out.println(exist(board, "ABCCED")); // true
                System.out.println(exist(board, "SEE"));    // true
                System.out.println(exist(board, "ABCB"));   // false
            }

            static boolean exist(char[][] board, String word) {

                int rows = board.length;
                int cols = board[0].length;

                // Try starting from every cell
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        if (dfs(board, word, i, j, 0)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            static boolean dfs(char[][] board, String word,
                               int r, int c, int index) {

                // Entire word matched
                if (index == word.length()) return true;

                // Boundary and mismatch checks
                if (r < 0 || c < 0 ||
                        r >= board.length || c >= board[0].length ||
                        board[r][c] != word.charAt(index)) {
                    return false;
                }

                // Mark cell as visited
                char temp = board[r][c];
                board[r][c] = '#';

                // Explore 4 directions
                boolean found =
                        dfs(board, word, r + 1, c, index + 1) ||
                                dfs(board, word, r - 1, c, index + 1) ||
                                dfs(board, word, r, c + 1, index + 1) ||
                                dfs(board, word, r, c - 1, index + 1);

                // Backtrack (restore cell)
                board[r][c] = temp;

                return found;
            }
        }
