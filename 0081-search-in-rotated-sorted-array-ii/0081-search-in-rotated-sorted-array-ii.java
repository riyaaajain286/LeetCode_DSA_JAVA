class Solution {
    public boolean search(int[] nums, int target) {
        int n=nums.length;
        int low=0,high=n-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(target==nums[mid]){
                return true;
            }
            //duplicates cannot determine sorted half
            if(nums[low]==nums[mid] && nums[high]==nums[mid]){
                low++;
                high--;
                continue;
            }
            else if(nums[mid]>=nums[low]){//inc.part of array left sorted
                if(target>=nums[low] && target<=nums[mid]){
                    high=mid-1;
                }
                else
                   low=mid+1;
            }
            else if(nums[mid]<=nums[high]){//right half sorted
                if(target>=nums[mid] && target<=nums[high])
                   low=mid+1;
                else
                   high=mid-1;
            }
        }
        return false;
    }
}