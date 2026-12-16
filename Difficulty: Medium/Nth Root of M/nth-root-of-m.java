class Solution {
    public int nthRoot(int n, int m) {
        // code here
        int s=0;
        int e=m;
        while(s<=e){
            int mid=s+(e-s)/2;
         long pow =1;
            for(int i=0;i<n;i++){
                pow =pow*mid;
            }
            if(pow==m){
                return mid;
            }else if(pow<m){
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return -1;
    }
}