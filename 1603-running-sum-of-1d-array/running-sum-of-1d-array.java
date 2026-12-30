class Solution {
    public int[] runningSum(int[] nums) {
         int[] rev = new int[nums.length];
        if (nums.length> 0) {
            rev[0] = nums[0];
        }
        for (int i=1;i<nums.length;i++) {
            rev[i] = rev[i - 1] + nums[i];
        }
        return rev;
    }
}