class Solution {
    //BS ON ANSWER
    public int shipWithinDays(int[] weights, int days) {
        int n=weights.length;
        int ans=0;
        int low=0,high=0;
        for(int i:weights){
            low=Math.max(low,i);//largest package
            high+=i;//sum of all packages
        }
        
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(weights,days,mid)){
                ans=mid;
                high=mid-1;
            }
            else
                low=mid+1;
        }
        return ans;
    }
    private boolean isPossible(int[] weights, int days, int minCapacity){
        int d=1,sum=0;
        for(int w:weights){
            if(sum+w<=minCapacity){
                sum+=w;
               
            }
            else{
                sum=w;
                d++;
            }
           
        }
        return d<=days;
    }
}