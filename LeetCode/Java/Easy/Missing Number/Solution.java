class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;

        Map<Integer,Integer> m=new HashMap<>();

        for(int i=0;i<=n;i++){
            m.put(i, 0);
        }

        for(int a: nums){
            m.put(a, 1);
        }

        for(Map.Entry<Integer, Integer> e: m.entrySet()){
            if(e.getValue()==0) return e.getKey();
        }

        return -1;
    }
    
}