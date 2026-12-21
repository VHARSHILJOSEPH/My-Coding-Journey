class Solution {
    public int searchInsert(int[] nums, int target) {     
        int l=0,r=nums.length-1;
        int ans=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]==target){
                r=mid-1;
                ans=mid;                
            }
            else if(nums[mid]<target){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        if(ans==-1){
            return l;

        }
        return ans;    
        
    }
}