class Solution {
    public int bulbSwitch(int n) {
        int ans=1;
        while(ans*ans<=n){
            ans++;
        }        
        return ans-1;        

    }
}