class Solution {
    public void sortColors(int[] nums) {

        

        for(int i=0;i<nums.length;i++){
            int small=nums[i];
            int si=i;
            for(int j=i;j<nums.length;j++){
                if(small>nums[j]){
                    small=nums[j];
                    si=j;
                }

            }
            int temp=nums[i];
            nums[i]=small;
            nums[si]=temp; 

        }
        return
    }
}