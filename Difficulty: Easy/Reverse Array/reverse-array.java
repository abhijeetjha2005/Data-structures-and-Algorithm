class Solution {
    public void reverse(int arr[],int l,int r){
        if(l>=r){
            return;
        }
          int temp=arr[l];
         arr[l]=arr[r];
         arr[r]=temp;
       
       reverse(arr,l+1,r-1);
    }

    public void reverseArray(int arr[]) {
        // code here
        int n=arr.length;
        int l=0;
        int r=n-1;
         reverse(arr,l,r);
    }
}