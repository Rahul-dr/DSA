class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int s1=0, s2=0;

        for(int s: gas){
            s1+=s;
        }
        for(int s: cost){
            s2+=s;
        }

        if(s1<s2) return -1;

        int tank=0;
        int start=0;
        for(int i=0;i<gas.length;i++){
            
            tank=tank-cost[i]+gas[i];
            System.out.println(tank);
            if(tank<0){
                start=i+1;
                tank=0;
            }

        }

        return start;

    }
}