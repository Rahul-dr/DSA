class Solution {
    public int climbStairs(int n) {
        if(n<=0) return 0;
        if(n==1) return 1;
        if(n==2) return 2;

        int res=0;
        for(int i=3;i<=n;i++){
            res=climbStairs(i-1)+climbStairs(i-2);
        }

        return res;
    }
}