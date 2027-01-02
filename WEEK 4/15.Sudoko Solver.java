class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }

    private boolean solve(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    for (char d = '1'; d <= '9'; d++) {
                        if (isValid(board, r, c, d)) {
                            board[r][c] = d;

                            if (solve(board)) {
                                return true;
                            }

                            board[r][c] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(char[][] board, int row, int col, char d) {
        int boxStartRow = 3 * (row / 3);
        int boxStartCol = 3 * (col / 3);

        for (int i = 0; i < 9; i++) {
            if (board[row][i] == d) {
                return false;
            }
            if (board[i][col] == d) {
                return false;
            }
            int boxRow = boxStartRow + i / 3;
            int boxCol = boxStartCol + i % 3;
            if (board[boxRow][boxCol] == d) {
                return false;
            }
        }
        return true;
    }
}
