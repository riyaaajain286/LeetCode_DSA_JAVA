class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int ans=-1;
        int max=0;
        for(int i:bloomDay){
            max=Math.max(max,i);
        }
        int start=0,end=max;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(canMakeMBouq(bloomDay,m,k,mid)){
                ans=mid;
                end=mid-1;
            }
            else
               start=mid+1;
        }
        return ans;
    }
    private boolean canMakeMBouq(int[] bloomDay, int m, int k, int minDays){
        int bouqCount=0,consecutiveCount=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=minDays){
                consecutiveCount++;
                if(consecutiveCount==k){
                     bouqCount++;
                     consecutiveCount=0;
                }
            }
            else
               consecutiveCount=0;
        }
        return bouqCount>=m;
    }
}