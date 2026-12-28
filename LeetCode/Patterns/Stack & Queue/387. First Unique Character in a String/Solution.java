class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> m=new LinkedHashMap<>();

        char[] c=s.toCharArray();
        for(char ch: c){
            m.put(ch, m.getOrDefault(ch, 0)+1);
        }

        for(Map.Entry<Character, Integer> e: m.entrySet()){
            if(e.getValue()==1){

                for(int i=0;i<c.length;i++){
                    if(e.getKey()==c[i]) return i;
                }    
            }    
            
        }
        
        return -1;
    }
}