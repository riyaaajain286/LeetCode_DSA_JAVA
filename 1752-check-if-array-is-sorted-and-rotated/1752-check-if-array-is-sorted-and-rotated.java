class Solution {
    public boolean check(int[] nums) {
        //for a rotated or sorted array at one index there will be element greater than next element so count++ for that position
        int count=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int next=nums[(i+1)%n];
            if(nums[i]>next)
               count++;
        }
        return count<=1;
    }
}