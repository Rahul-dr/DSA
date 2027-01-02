class Solution {
    public int rob(int[] nums) {
        int sum=0;
        int ps=0;
        int nb=0;
        for(int i=0;i<nums.length;i++){
            if(i==nb+1){
                int s=Math.max(sum, ps+nums[i]);
                if(s>sum){
                    ps=sum;
                    sum=s;
                    nb=i;
                }
            }else{
                ps=sum;
                sum=sum+nums[i];
                nb=i;
            }
            

        }
        return sum;
    }
}