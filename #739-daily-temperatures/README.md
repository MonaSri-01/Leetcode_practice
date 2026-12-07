# LeetCode 739 - Daily Temperatures

- **Difficulty:** Medium
- **Language:** Java
- **Topics:** Array, Stack, Monotonic Stack

## Approach

Used a monotonic decreasing stack to find the number of days until a warmer temperature for each day.

1. Initialize an answer array with the same length as the input array. Java automatically initializes its elements to `0`.
2. Use a stack to store the indices of days whose next warmer day has not yet been found.
3. Iterate through the temperatures array.
4. For each temperature, compare it with the temperature at the index on top of the stack.
5. If the current temperature is strictly greater, pop the previous index from the stack.
6. Calculate the difference between the current index and the popped index to determine the number of days waited.
7. Store this difference in the corresponding position of the answer array.
8. Push the current index onto the stack.
9. Return the answer array. Days without a warmer temperature retain the default value `0`.

The stack maintains a monotonic decreasing sequence of temperatures. Equal temperatures remain in the stack because an equal temperature is not considered warmer.

## Complexity Analysis

- **Time Complexity:** O(n) – Each index is pushed onto and popped from the stack at most once.
- **Space Complexity:** O(n) – The stack and answer array may each store up to n elements.