class Solution {
    public int[] productExceptSelf(int[] nums) {
        int length = nums.length;
        int[] prefix = new int[length];
        int[] postfix = new int[length];
        int[] res = new int[length];

        int idxl = 0;

        // Populate prefix
        for (int n : nums) {
            if (idxl == 0) {
                prefix[idxl] = n;
            } else {
                prefix[idxl] = n * prefix[idxl - 1];
            }
            idxl++;
        }

        // Populate postfix
        for (int i = length - 1; i >= 0; i--) {
            if (i == length - 1) {
                postfix[i] = nums[i];
            } else {
                postfix[i] = nums[i] * postfix[i + 1];
            }
        }

        // Populate res
        for (int i = 0; i < length; i++) {
            if (i == 0) {
                res[i] = postfix[i + 1];
            } else if (i == length - 1) {
                res[i] = prefix[i - 1];
            } else {
                res[i] = prefix[i - 1] * postfix[i + 1];
            }
        }

        return res;
        
    }
}  
