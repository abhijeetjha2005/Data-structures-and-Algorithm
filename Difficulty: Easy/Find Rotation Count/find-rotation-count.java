class Solution {
    public int findKRotation(int arr[]) {
        // Code here
        int n=arr.length;
        int s=0;
        int e=n-1;
        while(s<e){
            int mid=s+(e-s)/2;
            if(arr[mid]>=arr[e]){
                s=mid+1;
            }else{
                e=mid;
            }
        }
        return s;
        
    }
}