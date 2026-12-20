class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long ans=0;
        for(int i=0;i<n;i++){
            int small=Integer.MAX_VALUE;
            int largest=Integer.MIN_VALUE;
            for(int j=i;j<n;j++){
                small=Math.min(small,nums[j]);
                largest=Math.max(largest,nums[j]);
                ans=ans+(largest-small);
            }
            
        }
        return ans;
    }
}