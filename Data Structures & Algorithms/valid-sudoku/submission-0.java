class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> squares = new HashMap();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') continue;

                int squareIdx = (r / 3) * 3 + (c / 3); // The label of which square 
                if (rows.computeIfAbsent(r, k -> new HashSet<>()).contains(board[r][c]) || cols.computeIfAbsent(c, k -> new HashSet<>()).contains(board[r][c]) || squares.computeIfAbsent(squareIdx, k -> new HashSet<>()).contains(board[r][c])) {
                    return false;
                }

                rows.get(r).add(board[r][c]);
                cols.get(c).add(board[r][c]);
                squares.get(squareIdx).add(board[r][c]);
            }
        }

        return true;
    }
}
