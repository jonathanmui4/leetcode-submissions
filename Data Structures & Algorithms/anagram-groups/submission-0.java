class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Map char count of each string to list of anagrams
        HashMap<String, List<String>> result = new HashMap<>();

        for (String s : strs) {
            int[] freq = new int[26]; // 26 alphabets lowercase
            for (char c : s.toCharArray()) {
                freq[c - 'a']++;
            }
            String key = Arrays.toString(freq);
            result.putIfAbsent(key, new ArrayList<>());
            result.get(key).add(s);
        }

        return new ArrayList<>(result.values());
    }
}
