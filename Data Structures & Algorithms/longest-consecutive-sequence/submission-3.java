class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0; 

        Set<Integer> numSet = new HashSet<>();

        for (int n : nums) {
            numSet.add(n);
        }

        int longestStreak = 1;

        for (int n : numSet) {
            if (!numSet.contains(n - 1)) {
                if (!numSet.contains(n + 1)) {
                    continue;
                }

                int curr = n;
                int currStreak = 1;

                while (numSet.contains(curr + 1)) {
                    currStreak += 1;
                    curr += 1;
                }

                longestStreak = Math.max(longestStreak, currStreak);
            } 

        }

        return longestStreak;
        
    }
}
