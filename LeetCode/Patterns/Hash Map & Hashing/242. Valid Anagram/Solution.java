class Solution {
    public boolean isAnagram(String s, String t) {

        int[] count=new int[123];

        char[] c1=s.toCharArray();
        char[] c2=t.toCharArray();

        for(int i=0;i<c1.length;i++){
            count[c1[i]]++;
        }

        for(int i=0;i<c2.length;i++){
            count[c2[i]]--;
        }

        for(int n: count){
            if(n!=0) return false;
        }

        return true;
    }
}