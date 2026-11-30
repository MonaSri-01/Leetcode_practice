# LeetCode 680 - Valid Palindrome II

**Difficulty:** Easy  
**Language:** Python  
**Topics:** Two Pointers, Strings, Greedy

## Approach

Used the **Two Pointers** technique to check whether the given string can become a palindrome by deleting at most one character.

1. Initialize two pointers:
   - `start` at the beginning of the string.
   - `end` at the last character.
2. Compare the characters at both pointers.
3. If they match, move `start` forward and `end` backward.
4. If they do not match, try two possibilities:
   - Skip the character at `start` and check whether the remaining substring is a palindrome.
   - Skip the character at `end` and check whether the remaining substring is a palindrome.
5. Return `True` if either possibility forms a palindrome; otherwise, return `False`.
6. If all characters match without needing a deletion, return `True`.

A helper function `isPalindrome()` checks whether a given substring is a palindrome using two pointers.

## Complexity Analysis

- **Time Complexity:** O(n) – The main traversal takes O(n), and at most two additional palindrome checks take O(n).
- **Space Complexity:** O(1) – Uses only a constant amount of extra space.