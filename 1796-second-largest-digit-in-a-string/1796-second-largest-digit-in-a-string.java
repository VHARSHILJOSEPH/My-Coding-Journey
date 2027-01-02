class Solution {
    public int secondHighest(String s) {
       TreeSet<Integer> descTs = new TreeSet<>(Collections.reverseOrder());
       int max1=-1;
       int max2=-1;
       for(char ch:s.toCharArray()){
        if (ch >= 'a' && ch <= 'z') {
                continue;
            }
            int dig = ch - '0';
            if (dig > max1) {
                max2 = max1;
                max1 = dig;
            }
            else if(dig < max1 && dig>=max2){
                max2=dig;
            }



        
       }
       return max2;
       
    }
       
    
}