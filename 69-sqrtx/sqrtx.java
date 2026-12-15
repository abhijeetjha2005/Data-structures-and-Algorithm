class Solution {
    public int mySqrt(int x) {
        int s=0;
        int e=x;
        int ans=-1;
        while(s<=e){
            int mid =s+(e-s)/2;
            long sq=(long)mid*mid;
            if(sq==x){
                ans= mid;
                s=mid+1;
            }else if(sq>x){
                e=mid-1;
            }else{
                  ans=mid;
                  s=mid+1;
            }
        }
        return ans;
    }
}