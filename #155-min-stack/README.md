# LeetCode 155 - Min Stack

- **Difficulty:** Medium
- **Language:** Java
- **Topics:** Stack, Design

## Approach

Used a stack of integer arrays to store both the actual value and the minimum value at each level of the stack.

Each stack entry contains:
- `value` – the element pushed onto the stack.
- `min` – the minimum element in the stack up to that point.

1. Initialize an empty stack and set the minimum value to `Integer.MAX_VALUE`.
2. **Push:** Compare the incoming value with the current minimum. Update the minimum if the incoming value is smaller, then push both the value and the current minimum as an integer array.
3. **Pop:** Remove the top entry. If the stack is not empty, retrieve the minimum from the new top entry. Otherwise, reset the minimum to `Integer.MAX_VALUE`.
4. **Top:** Retrieve the actual value from the top entry without removing it.
5. **GetMin:** Retrieve the minimum value stored in the top entry.

Storing the minimum alongside every element allows the previous minimum to be restored automatically when an element is removed.

## Complexity Analysis

Let n be the number of elements in the stack.

- **Time Complexity:** O(1) – Push, pop, top, and getMin operations take constant time.
- **Space Complexity:** O(n) – Each element is stored along with its corresponding minimum value.