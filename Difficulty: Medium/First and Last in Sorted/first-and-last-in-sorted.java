class Solution {
    public static int first(int arr[],int x){
        int n=arr.length;
        int s=0;
        int e=n-1;
        int ans=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==x){
                ans=mid;
                e=mid-1;
            }else if(arr[mid]<x){
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return ans;
    }
    public static int last(int arr[],int x){
        int n=arr.length;
        int s=0;
        int e=n-1;
        int ans=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==x){
                ans=mid;
                s=mid+1;
            }else if(arr[mid]<x){
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return ans;
    }
    ArrayList<Integer> find(int arr[], int x) {
        // code here
        ArrayList<Integer> ans=new ArrayList<>();
        int first= first(arr,x);
        int last=last(arr,x);
        ans.add(first);
        ans.add(last);
        return ans;
    }
}
