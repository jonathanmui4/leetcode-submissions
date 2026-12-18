class Solution {
    public int[] productExceptSelf(int[] nums) {
        int length = nums.length;
        int[] res = new int[length];
        Arrays.fill(res, 1);
        int prefix = 1;
        int postfix = 1;

        for (int i = 0; i < length; i++) {
            if (i != 0) {
                prefix *= nums[i - 1];
                res[i] = prefix;
            }
        }

        for (int i = length - 1; i >= 0; i--) {
            if (i != length - 1) {
                postfix *= nums[i + 1];
                res[i] *= postfix;
            }
        }

        return res;
        
    }
}  
