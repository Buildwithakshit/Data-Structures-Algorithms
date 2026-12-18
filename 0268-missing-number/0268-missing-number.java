class Solution {
    public int missingNumber(int[] nums) {
        int xorVal = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xorVal ^= i ^ nums[i];
        }
        return xorVal;
    }
}