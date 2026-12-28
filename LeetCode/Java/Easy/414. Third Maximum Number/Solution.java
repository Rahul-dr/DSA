class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);

        int[] nArr=new int[nums.length];

        int j=0;
        for (int i = nums.length - 1; i >= 0; i--) {
            nArr[j]=nums[i];
            j++;
        }

        int count=3;

        if(count>nums.length) return nums[nums.length-1];

        int prev=Integer.MIN_VALUE;
        for(int i=0;i<nArr.length;i++){
            if(prev!=nArr[i]){
                count--;
            }
            
            if(count==0){
                return nArr[i];
            }
            prev = nArr[i];

        }

        return nums[nums.length-1];
    }
}