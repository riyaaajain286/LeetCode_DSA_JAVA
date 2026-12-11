class Solution {
    public int singleNonDuplicate(int[] nums) {
        // - Before the single element, index of pairs are (even, odd).
//      - After the single element, index of pairs are (odd, even).
        int n=nums.length;
        int low=0,high=n-1;
        while(low<high){
          int mid=low+(high-low)/2;
          //make mid even
          if(mid%2==1){
            mid--;
          }
        //   If nums[mid] == nums[mid + 1], the pair is correct. The single element must be on the right.
          if(nums[mid]==nums[mid+1]){
            low=mid+2;
          }
        //   Otherwise, the single element is on the left (including mid).
          else{
            high=mid;
          }
        }
        return nums[low];
    }
}