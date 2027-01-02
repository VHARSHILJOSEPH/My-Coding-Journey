class Solution {
    public int secondHighest(String s) {
       TreeSet<Integer> descTs = new TreeSet<>(Collections.reverseOrder());
       for(char ch:s.toCharArray()){
        if(ch>='0' && ch<='9'){
            descTs.add(ch-'0');
        }
       }
       if(descTs.isEmpty()){
            return -1;
        }
        descTs.pollFirst();
        if(descTs.isEmpty()){
            return -1;
        }
        return descTs.pollFirst();
    }
       
    
}