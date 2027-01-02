class Solution {
    public double pow(double x,long power){
           if(power==0){
            return 1;
        }
       double half=pow(x,power/2);
       double ans=half*half;
       if(power%2==0){
        return ans;
       }else{
        return x*ans;
       }
    }
    public double myPow(double x, int n) {
    long power=n;
     if(power<0){
        power=-power;
        return 1.0/pow(x,power);
     }

     return pow(x,power);

      }
    }
