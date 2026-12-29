class Solution {
    public boolean canJump(int[] nums) {
        int count=1;

        if(nums.length==1) return true;

        for(int i=nums.length-2;i>=0;i--){
            if(nums[i]<count){
                count++;
            }else{
                count=1;
            }
        }

        if(count>nums[0]) return false;
        return true;
    }
}