class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=firstOccurence(nums,target);
        int last=LastOccurence(nums,target);
        return new int[]{first,last};
    }
    private int firstOccurence(int[] nums,int target){
        int n=nums.length;
        int low=0,high=n-1,ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                ans=mid;
                high=mid-1;
            }
            else if(nums[mid]>target){
                high=mid-1;
            }
            else
               low=mid+1;
        }
        return ans;
    }

    private int LastOccurence(int[] nums,int target){
        int n=nums.length;
        int low=0,high=n-1,ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                ans=mid;
                low=mid+1;
            }
            else if(nums[mid]>target){
                high=mid-1;
            }
            else
               low=mid+1;
        }
        return ans;
    }
}