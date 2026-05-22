

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Handle edge case
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }

        // Collectors.groupingBy returns a Map<String, List<String>>. 
        // We extract the .values() and wrap them into a new ArrayList.
        return new ArrayList<>(
            Arrays.stream(strs)
                  .collect(Collectors.groupingBy(Solution::buildKey))
                  .values()
        );
    }

    private static String buildKey(String str) {
        int[] freq = new int[26];
        for (char c : str.toCharArray()) {
            freq[c - 'a']++;
        }
        // Converts the array to a stable string pattern, e.g., "[1, 0, 1, ...]"
        return Arrays.toString(freq);
    }
}