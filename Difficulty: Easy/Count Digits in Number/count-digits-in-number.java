class Solution {
    public int countDigits(int n) {
        // Code here
        int cnt=0;
        if(n==0){
            return 1;
        }
        while(n>0){
            cnt++;
            n=n/10;
        }
        return cnt;
    }
}