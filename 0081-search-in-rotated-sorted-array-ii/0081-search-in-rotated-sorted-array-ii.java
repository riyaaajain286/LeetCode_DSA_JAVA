class Solution {
    public boolean search(int[] nums, int target) {
        int n=nums.length;
        int low=0,high=n-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(target==nums[mid]){
                return true;
            }
            else if(nums[mid]>=nums[low]){//inc.part of array
                if(target>=nums[low] && target<=nums[mid]){
                    high=mid-1;
                }
                else
                   low=mid+1;
            }
            else if(nums[mid]<=nums[high]){
                if(target>=nums[mid] && target<=nums[high])
                   low=mid+1;
                else
                   high=mid-1;
            }
        }
        return false;
    }
}