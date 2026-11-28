class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int left = 0;
        int right = 0;
        while( right < (nums.length -1)){
            int far = 0;
            for(int i = left ; i <= right; i++){
                far = Math.max( i + nums[i] , far );
            }
            left = right+1;
            right =far;
            jumps = jumps+1;
        }
        return jumps;
    }
}
// class Solution {
//     public static int recurse(int index , int jumps , int[] nums , int[][] dp){
//         if(index >= nums.length-1){
//             return jumps;
//         }
//         if(dp[index][jumps] != -1){
//             return dp[index][jumps];
//         }
//         int mini =  Integer.MAX_VALUE;
//         for(int i = 1 ; i <= nums[index] ; i++){
//             mini = Math.min(mini , recurse(index+i , jumps+1 , nums ,dp));
//         }
//         return dp[index][jumps] = mini;
//     }
//     public int jump(int[] nums) {
//         int n = nums.length;
//         int[][] dp = new int[n][n];
//         for (int[] row : dp) {
//             Arrays.fill(row, -1);
//         }
//         return recurse(0 , 0 , nums,dp);
//     }
// }