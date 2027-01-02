class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int[] r=new int[n+1];

        r[0]=0;
        r[1]=0;

        for(int i=2; i<=n;i++){
            int fo=r[i-1]+cost[i-1];
            int ft=r[i-2]+cost[i-2];

            r[i]=Math.min(fo,ft);
        }

        return r[n];
    }
}