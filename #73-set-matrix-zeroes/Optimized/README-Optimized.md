# LeetCode 73 - Set Matrix Zeroes

- **Difficulty:** Medium
- **Language:** Python
- **Topics:** Array, Matrix

## Approach

Used two separate boolean arrays to keep track of the rows and columns that need to be set to zero.

1. Initialize a boolean array `row` to track which rows contain at least one zero.
2. Initialize a boolean array `col` to track which columns contain at least one zero.
3. Traverse the original matrix and identify all cells containing zero.
4. Whenever a zero is found at position `(r, c)`, mark `row[r]` and `col[c]` as `True`.
5. Traverse the row tracking array. For every row marked `True`, set all elements in that row to zero.
6. Traverse the column tracking array. For every column marked `True`, set all elements in that column to zero.

Using separate tracking arrays ensures that newly created zeros are not mistaken for original zeros during the process.

## Complexity Analysis

Let m be the number of rows and n be the number of columns.

- **Time Complexity:** O(m × n) – The matrix is traversed three times: once to identify zeros, once to update rows, and once to update columns.
- **Space Complexity:** O(m + n) – Two boolean arrays are used to track the rows and columns that need to be zeroed.