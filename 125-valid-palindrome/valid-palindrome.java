class Solution {
    public boolean reverse(String s,int l,int r){
        if(l>=r){
            return true;
        }

        if (!Character.isLetterOrDigit(s.charAt(l))) {
            return reverse(s, l + 1, r);
        }

        if (!Character.isLetterOrDigit(s.charAt(r))) {
            return reverse(s, l, r - 1);
        }
       if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r))){
        return false;
       }


       return  reverse(s,l+1,r-1);
    }
    public boolean isPalindrome(String s) {
        int n=s.length();
        int l=0;
        int r=n-1;
    return    reverse(s,l,r);
    }
}