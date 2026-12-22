class Solution {
    public int[] searchRange(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        int low=-1,high=-1;
        
        while (l <= r) {
            int mid = l + (r - l) / 2;            
            if (nums[mid] == target) {
                low=mid;
                r=mid-1;
            } else if (nums[mid] < target) {
                l = mid + 1; // Target is in the right half
            } else {
                r = mid - 1; // Target is in the left half
            }
        }

        l = 0;
        r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;            
            if (nums[mid] == target) {
                high=mid;
                l=mid+1;
            } else if (nums[mid] < target) {
                l = mid + 1; // Target is in the right half
            } else {
                r = mid - 1; // Target is in the left half
            }
        }
        return new int[]{low,high};
    }
}