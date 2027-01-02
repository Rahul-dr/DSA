class Solution {
    public int rob(int[] nums) {
        int s1=0, s2=0;

        int i=0;
        while(i<nums.length){
            s1+=nums[i];
            i=i+2;
        }

        int j=0;
        while(j<nums.length){
            s2+=nums[j];
            j=j+2;
        }

        int res=Math.max(s1, s2);
        return res;
    }
}