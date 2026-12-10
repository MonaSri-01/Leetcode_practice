class Solution {
    public void setZeroes(int[][] matrix) {
        int row_len = matrix.length;
        int col_len = matrix[0].length;
        int c_row, c_col;

		// 2D ArrayList to store index of zeroes in the matrix
        ArrayList<ArrayList<Integer>> zero_ind = new ArrayList<>(); 
        
		// 2D ArrayList to represent the direction of movements
        ArrayList<ArrayList<Integer>> dir = new ArrayList<>();
        dir.add (new ArrayList<>(Arrays.asList(-1, 0))); // top
        dir.add (new ArrayList<>(Arrays.asList(0, 1))); // right
        dir.add (new ArrayList<>(Arrays.asList(1, 0))); // bottom
        dir.add (new ArrayList<>(Arrays.asList(0, -1))); // left

		// Store the indices of zeroes in the matrix
        for (int row = 0; row < row_len; row ++){
            for (int col = 0; col < col_len; col ++){
                if (matrix[row][col] == 0)
                    zero_ind.add (new ArrayList<>(Arrays.asList(row, col)));
            }
        }
        
		// For each zero position, iterate through all the four directions
        for (ArrayList<Integer> pos : zero_ind){
            for (ArrayList<Integer> d : dir){
                c_row = pos.get(0) + d.get(0);
                c_col = pos.get(1) + d.get(1);
				
				// Check for boundary conditions before jumping to the cell 
                while (c_row < row_len && c_row >= 0 && c_col < col_len && c_col >= 0){
                    matrix[c_row][c_col] = 0; // Set the visited cell to 0
                    c_row += d.get(0);
                    c_col += d.get(1);
                }
            } 
        }
    }
}