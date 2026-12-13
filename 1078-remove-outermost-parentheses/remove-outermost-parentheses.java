class Solution {
    public String removeOuterParentheses(String s) {
     int n=s.length();
     StringBuilder ans=new StringBuilder();
     int cnt=0;
        for(int i=0;i<n;i++){
        if(s.charAt(i)=='('){
          if(cnt>0){
            ans.append(s.charAt(i));
          }
             cnt++;
        }else{
            cnt--;
              if(cnt>0){
            ans.append(s.charAt(i));
          }
        }
        }
        return ans.toString();
    }
}