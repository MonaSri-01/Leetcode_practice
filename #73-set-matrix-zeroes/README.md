# LeetCode 73 - Set Matrix Zeroes

- **Difficulty:** Medium
- **Language:** Java
- **Topics:** Array, Matrix, Simulation

## Approach

Used a direction-based traversal to set the corresponding rows and columns to zero.

1. Initialize a 2D ArrayList `zero_ind` to store the positions of all cells containing zero.
2. Define four directions to represent upward, rightward, downward, and leftward movements.
3. Traverse the original matrix and collect the row and column indices of every cell containing zero.
4. Iterate through the stored zero positions.
5. For each zero position, traverse in all four directions until the matrix boundaries are reached.
6. Set every visited cell to zero.

Storing the original zero positions before modifying the matrix prevents newly created zeros from being treated as original zero positions.

## Complexity Analysis

Let m be the number of rows, n be the number of columns, and k be the number of original zero elements.

- **Time Complexity:** O(m × n + k × (m + n)) – Scanning the matrix takes O(m × n), and each original zero can trigger traversal across its row and column.
- **Space Complexity:** O(k) – The positions of the original zero elements are stored in a 2D ArrayList.