class Solution {
    public int maxSubArray(int[] nums) {
        int maxx=Integer.MIN_VALUE;

        
        for(int i=0;i<nums.length;i++){
            int sum=nums[i];
            for(int j=i;j<nums.length;j++){
                if(i==j){
                    sum=nums[i];
                    maxx=Math.max(maxx, sum);
                    
                }else{
                    sum+=nums[j];
                    maxx=Math.max(maxx, sum);

                }

            }
        }

        return maxx;
    }
}