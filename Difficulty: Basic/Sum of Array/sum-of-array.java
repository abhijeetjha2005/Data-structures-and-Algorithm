class Solution {
    public int sum(int arr[],int n){
          
        if(n==0){
            return 0;
        }
        int ans=arr[n-1]+sum(arr,n-1);
        return ans;
    }
    public int arraySum(int arr[]) {
        // code here
        int n=arr.length;
       return sum(arr,n);
    }
}
