class Solution {
    public int climbStairs(int n) {
        if(n<=2) return mn;

        int res=0;
        int prev=1;
        int curr=2;
        for(int i=3;i<=n;i++){
            res=curr+prev;
            prev=curr;
            curr=res;
        }

        return res;
    }
}