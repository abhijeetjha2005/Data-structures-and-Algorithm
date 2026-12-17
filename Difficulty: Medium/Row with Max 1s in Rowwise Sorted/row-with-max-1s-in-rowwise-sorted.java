class Solution {
    public int rowWithMax1s(int[][] arr) {
        // code here
        int row= arr.length;
        int col=arr[0].length;
        int ans=-1;
        int max=0;
        for(int i=0;i<row;i++){
            int cnt =0;
            for(int j=0;j<col;j++){
              if(arr[i][j]==1){
                  cnt++;
              }
            }
            if(max<cnt){
                max=cnt;
            ans=i;
            }
        }
        return ans;
    }
};