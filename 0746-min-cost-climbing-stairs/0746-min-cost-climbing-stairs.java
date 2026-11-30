class Solution {
    public static int calculate(int[] cost,int[] dp,int n){
        if(n==0){
            return cost[0];
        }
        if(n==1){
            return cost[1];
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        return dp[n]=cost[n]+Math.min(calculate(cost,dp,n-1),calculate(cost,dp,n-2));
    }
    public int minCostClimbingStairs(int[] cost) {
        int[] dp=new int[cost.length];
        int n=cost.length;
        
        Arrays.fill(dp,-1);
        return Math.min(calculate(cost,dp,n-1),calculate(cost,dp,n-2));
     
        
    }
}