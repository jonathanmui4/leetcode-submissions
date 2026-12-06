class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> numPos = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            numPos.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (numPos.containsKey(diff) && numPos.get(diff) != i){
                return new int[] {i, numPos.get(diff)};
            }
        }

        return new int[] {};
        
    }
}
