class Solution {
    public int secondHighest(String s) {
        int max1=0;
        int max2=-1;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                max1=Math.max(max1,ch-'0');
            }
        }
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch) && (ch-'0'!=max1 && ch -'0'>=max2)){                
                    max2=ch-'0';          
                }
        }
        
        
        return max2;
    }
}