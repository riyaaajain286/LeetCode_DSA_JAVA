class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=firstAndLastOccurence(nums,target,true);
        int last=firstAndLastOccurence(nums,target,false);
        return new int[]{first,last};
    }
    private int firstAndLastOccurence(int[] nums,int target,boolean index){
        int n=nums.length;
        int low=0,high=n-1,ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            
            if(nums[mid]>target){
                high=mid-1;
            }
            else if(nums[mid]<target)
               low=mid+1;
            else{
                ans=mid;
                if(index)
                   high=mid-1;//for first position
                else
                  low=mid+1;//for last position
            }
        }
        return ans;
    }

   
}