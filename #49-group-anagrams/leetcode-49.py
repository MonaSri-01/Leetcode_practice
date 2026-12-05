class Solution:
    def groupAnagrams(self, strs: list[str]) -> list[list[str]]:
        group_index = dict()
        grouped_anagrams = []

        strs.sort()
        
        for ind in range (len(strs)):
            sorted_str = "".join (sorted(strs[ind]))
            group_index.setdefault (sorted_str, []).append(strs[ind])
        
        for group in group_index.values():
            grouped_anagrams.append (group)
        
        return grouped_anagrams
