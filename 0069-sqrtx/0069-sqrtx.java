class Solution {
    public int mySqrt(int x) {
        //here our goal is to find largest no whose square is equal to or less than x
        int low=1;
        int high=x/2;
        int ans=1;
        if(x<2){
            return x;
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            //avoids integer overflow
            if(mid<=x/mid){//==mid*mid<=x
                ans=mid;//maybe bigger answer can exist so search in right half
                low=mid+1;
            }
            else
               high=mid-1;
        }
        return ans;
    }
}