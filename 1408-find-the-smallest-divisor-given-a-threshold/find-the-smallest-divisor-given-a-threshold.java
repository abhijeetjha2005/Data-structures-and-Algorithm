class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n=nums.length;
        int s=1;
        int max=0;
        for(int i=0;i<n;i++){
            max=Math.max(max,nums[i]);
        }
        int e=max;
        int ans =0;
        while(s<=e){
            int mid =s+(e-s)/2;
             int sum=0;
        for(int i=0;i<n;i++){
            sum+=(nums[i]+mid-1)/mid;
        }
     
            if(sum<=threshold){
                ans=mid;
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
     return ans;
    }
}