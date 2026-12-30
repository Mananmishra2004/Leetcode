class Solution {
    public int[] runningSum(int[] nums) {
        int result[] = new int [nums.length];
        int runningSum = 0;
        result[0] = nums[0];

        for (int i =1; i<nums.length;i++){
            // runningSum = runningSum + nums[i];
            // result[i] = runningSum ;

            result[i] = result[i-1]+nums[i];
        }
        return result;
    }
}