class Solution {
    public int maximumSum(int[] arr) {
        int noDelete = arr[0];
        // int oneDelete = Integer.MIN_VALUE;
        int oneDelete = 0;
        int res = arr[0];

        for (int i =1; i<arr.length; i++){
            int prevNodelete = noDelete;
            int prevOneDelete = oneDelete;
            noDelete = Math.max(noDelete+arr[i],arr[i]);
            // int v2 = 0;
            // if(prevOneDelete ==Integer.MIN_VALUE){
            //     v2 =arr[i];
            // }else{
            //     v2 =prevOneDelete+arr[i];
            // }
            oneDelete= Math.max(oneDelete+arr[i],prevNodelete);

            res = Math.max(res, Math.max(noDelete,oneDelete));


            
        }
        return res;
    }
}