class Solution {
    public int maxProduct(int[] nums) {
        int minBest = nums[0];
        int maxBest = nums[0];
        int res = nums[0];


        for (int i =1 ; i<nums.length; i++){
           int v1 = minBest*nums[i];
           int v2 = maxBest*nums[i];
           int v3 = nums[i];

            minBest = Math.min(v1,Math.min(v2,v3));
            maxBest = Math.max(v1,Math.max(v2,v3));
            res = Math.max(res,Math.max(minBest,maxBest));
        }
        return res;
    }
}