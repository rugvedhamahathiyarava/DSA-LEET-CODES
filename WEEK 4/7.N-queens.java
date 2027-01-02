class Solution {
    public java.util.List<java.util.List<String>> solveNQueens(int n) {
        java.util.List<java.util.List<String>> result = new java.util.ArrayList<>();
        char[][] board = new char[n][n];
        for (int r = 0; r < n; r++) {
            java.util.Arrays.fill(board[r], '.');
        }

        boolean[] cols = new boolean[n];
        boolean[] mainDiag = new boolean[2 * n - 1];
        boolean[] antiDiag = new boolean[2 * n - 1];

        backtrack(0, n, board, cols, mainDiag, antiDiag, result);
        return result;
    }

    private void backtrack(
            int row,
            int n,
            char[][] board,
            boolean[] cols,
            boolean[] mainDiag,
            boolean[] antiDiag,
            java.util.List<java.util.List<String>> result) {
        if (row == n) {
            java.util.List<String> config = new java.util.ArrayList<>(n);
            for (int r = 0; r < n; r++) {
                config.add(new String(board[r]));
            }
            result.add(config);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;
            if (cols[col] || mainDiag[d1] || antiDiag[d2]) {
                continue;
            }

            board[row][col] = 'Q';
            cols[col] = true;
            mainDiag[d1] = true;
            antiDiag[d2] = true;

            backtrack(row + 1, n, board, cols, mainDiag, antiDiag, result);

            board[row][col] = '.';
            cols[col] = false;
            mainDiag[d1] = false;
            antiDiag[d2] = false;
        }
    }
}
