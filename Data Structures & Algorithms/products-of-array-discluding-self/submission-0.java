class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] output = new int[nums.length];
        // 1, 1, 2, 8
        //  48,24,6,1
        int pre = 1;
        int suf = 1;
        for(int i = 0; i<nums.length; i++) {
            prefix[i] = pre;
            pre *= nums[i];
        }

        for(int j = nums.length-1; j>=0; j--) {
            output[j] = prefix[j] * suf;
            suf *= nums[j];
        }

        return output;
    }
}  
