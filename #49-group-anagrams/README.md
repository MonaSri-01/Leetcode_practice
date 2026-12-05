# LeetCode 49 - Group Anagrams

- **Difficulty:** Medium
- **Language:** Python
- **Topics:** Array, Hash Table, String, Sorting

## Approach

Used a dictionary to group strings that are anagrams of each other.

1. Initialize an empty dictionary to store anagram groups.
2. Iterate through each string in the input list.
3. Sort the characters of each string alphabetically and join them to form a common key.
4. Use `setdefault()` to create an empty list for a new key or retrieve the existing list.
5. Append the original string to the corresponding list.
6. Collect all dictionary values into the final result.

Strings with the same sorted characters are grouped together because they are anagrams of each other.

## Complexity Analysis

Let:
- `n` be the number of strings.
- `k` be the maximum length of a string.

- **Time Complexity:** O(n × k log k) – Each string is sorted individually, taking O(k log k), and dictionary operations take O(1) on average.
- **Space Complexity:** O(n × k) – The dictionary stores the strings and their corresponding sorted keys, along with the grouped result.