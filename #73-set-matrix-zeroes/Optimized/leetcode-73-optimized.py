class Solution:
    def setZeroes(self, matrix: list[list[int]]) -> None:
        row = [False] * len(matrix)
        col = [False] * len(matrix[0])

        # If the matrix position has 0, mark the row and column as True
        for r in range (len(matrix)):
            for c in range (len(matrix[0])):
                if matrix[r][c] == 0:
                    row[r] = True
                    col[c] = True

        # Traverse the row to find the zero positioned row in the matrix
        for r in range (len(row)):
            if row[r] == True:
                for c in range (len(col)):
                    # Set the index to 0 for the corresponding row in the matrix
                    matrix[r][c] = 0 
        
        # Traverse the col to find the zero positioned col in the matrix
        for c in range (len(col)):
            if col[c] == True:
                for r in range (len(row)):
                    # Set the index to 0 for the corresponding column in the matrix
                    matrix[r][c] = 0 
        