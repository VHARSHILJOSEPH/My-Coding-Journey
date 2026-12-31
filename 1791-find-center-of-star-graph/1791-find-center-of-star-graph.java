class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int [] ar : edges){
            mp.put(ar[0],mp.getOrDefault(ar[0],0)+1);
            mp.put(ar[1],mp.getOrDefault(ar[1],0)+1);
        }
        for(int i : mp.keySet()){
            if(mp.get(i)==n){
                return i;
            }
        }
        return -1;

        
    }
}