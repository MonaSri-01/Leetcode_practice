# LeetCode 1006 - Clumsy Factorial

- **Difficulty:** Medium
- **Language:** Java
- **Topics:** Stack, Math, Simulation

## Approach

Used a stack to evaluate the clumsy factorial expression by following the repeating sequence of operations: multiplication (`*`), division (`/`), addition (`+`), and subtraction (`-`).

1. Initialize `tmp` with `n` and use a counter to track the current operation.
2. Apply multiplication and division directly to `tmp`.
3. Push numbers that need to be added onto the stack.
4. For subtraction, push the current intermediate result and negate the next number.
5. Repeat the operation sequence using the counter modulo 4.
6. Finally, pop all remaining values from the stack and add them to obtain the result.

## Complexity Analysis

- **Time Complexity:** O(n) – Each number is processed once, and each stack element is pushed and popped at most once.
- **Space Complexity:** O(n) – The stack may store up to O(n) elements.
