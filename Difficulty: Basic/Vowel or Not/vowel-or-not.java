class Solution {
    public boolean isVowel(char ch) {
        // code here
              ch = Character.toLowerCase(ch);
      if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
          return true;
      }else{
          return false;
      }
    }
}