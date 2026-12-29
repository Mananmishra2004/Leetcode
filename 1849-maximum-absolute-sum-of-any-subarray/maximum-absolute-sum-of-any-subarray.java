class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int minBest = nums[0];
        int maxBest =nums[0];
        int res =Math.abs( nums[0]);

        for(int i=1; i<nums.length;i++){
            minBest = Math.min(minBest+nums[i],nums[i]);
            maxBest = Math.max(maxBest+nums[i],nums[i]); 
            res = Math.max(res,Math.max(Math.abs(minBest),Math.abs(maxBest)));   
        }
        

            
        return res;
    }
}