class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0;
        for(int n :nums){
            sum+=n;
        }
        long ans=Long.MAX_VALUE;
        long leftsum=0;
        int ansindex=0;
        for(int i=0;i<nums.length;i++){
            leftsum+=nums[i];
            long  rightsum=sum-leftsum;           
            long  rightAvg = (i == nums.length - 1) ? 0 : rightsum / (nums.length - i - 1);
            long avg=Math.abs((leftsum/(i+1))-rightAvg);
            if(avg<ans){
                ansindex=i;
                ans=avg;
            }

        }
        return ansindex;
        
    }
}