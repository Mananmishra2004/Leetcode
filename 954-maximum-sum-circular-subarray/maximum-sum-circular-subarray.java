class Solution {
    public int maxSubarraySumCircular(int[] nums) {
    //    case 1
    int maxSum = nums[0];
    int resMax = nums[0];
    int minSum = nums[0];
    int resMin = nums[0];
    int totalSum = nums[0];
    for (int i=1; i<nums.length; i++){
        maxSum = Math.max(maxSum+nums[i],nums[i]);
        // i = 1
        // 5-3|-3=>2 max res=>2
        // i=2
        // 2+5|5=>7 max  res=>7

        
        minSum = Math.min(minSum+nums[i],nums[i]);
        resMin = Math.min (resMin, minSum);
        // i = 1

        //  5-3|-3=>-3 min resmin=>-3
        // i=2
        //  -3+5|5=>2 min resmin=>-3
        totalSum = totalSum+nums[i];
        // 5-3=>2+5=>7

        resMax = Math.max(resMax,maxSum);

      
        // resmax = 7
        // resmin = -3
        // total = 7
    } 
    // all element are negative 
    if(resMax<0){
        return resMax;
    }
    // case 2 circular array 
    // 7, 7--3=> 10===> 7,10==> max is 10
    return resMax = Math.max(resMax,totalSum - resMin);


    }
}

//  time O(n); one loop 
//  space O(1); non memory space  use